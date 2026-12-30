
package persistence;

import entities.Album;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for AlbumDaoImpl using mocked database connections.
 *
 * @author Niharika Madan
 */
class AlbumDaoTest {

    private Connector connector;
    private Connection connection;
    private PreparedStatement statement;
    private ResultSet resultSet;
    private AlbumDao albumDao;

    @BeforeEach
    void setUp() throws SQLException {
        connector = mock(Connector.class);
        connection = mock(Connection.class);
        statement = mock(PreparedStatement.class);
        resultSet = mock(ResultSet.class);

        when(connector.getConnection()).thenReturn(connection);
        when(connection.prepareStatement(anyString())).thenReturn(statement);
        when(statement.executeQuery()).thenReturn(resultSet);

        albumDao = new AlbumDaoImpl(connector);
    }

    @Test
    void getAlbumsByArtistIdReturnsMatchingAlbums() throws SQLException {
        when(resultSet.next()).thenReturn(true, true, false);
        when(resultSet.getInt("album_id")).thenReturn(1, 2);
        when(resultSet.getInt("artist_id")).thenReturn(1, 1);
        when(resultSet.getString("album_title")).thenReturn("1989", "Midnights");
        when(resultSet.getDate("release_date")).thenReturn(null, null);
        when(resultSet.getString("description")).thenReturn("Album one", "Album two");

        List<Album> albums = albumDao.getAlbumsByArtistId(1);

        assertEquals(2, albums.size());
        assertEquals("1989", albums.get(0).albumTitle());
        assertEquals("Midnights", albums.get(1).albumTitle());
        verify(statement).setInt(1, 1);
        verify(connector).freeConnection();
    }

    @Test
    void getAlbumsByArtistIdReturnsEmptyListWhenNoAlbumsExist() throws SQLException {
        when(resultSet.next()).thenReturn(false);

        List<Album> albums = albumDao.getAlbumsByArtistId(999);

        assertNotNull(albums);
        assertTrue(albums.isEmpty());
        verify(connector).freeConnection();
    }

    @Test
    void getAlbumByIdReturnsAlbumWhenFound() throws SQLException {
        when(resultSet.next()).thenReturn(true);
        when(resultSet.getInt("album_id")).thenReturn(1);
        when(resultSet.getInt("artist_id")).thenReturn(1);
        when(resultSet.getString("album_title")).thenReturn("1989");
        when(resultSet.getDate("release_date")).thenReturn(null);
        when(resultSet.getString("description")).thenReturn("Album description");

        Optional<Album> result = albumDao.getAlbumById(1);

        assertTrue(result.isPresent());
        assertEquals("1989", result.get().albumTitle());
        assertEquals(1, result.get().artistId());
        verify(statement).setInt(1, 1);
        verify(connector).freeConnection();
    }

    @Test
    void getAlbumByIdReturnsEmptyWhenAlbumDoesNotExist() throws SQLException {
        when(resultSet.next()).thenReturn(false);

        Optional<Album> result = albumDao.getAlbumById(999);

        assertTrue(result.isEmpty());
        verify(connector).freeConnection();
    }

    @Test
    void searchAlbumsByTitleReturnsMultipleMatches() throws SQLException {
        when(resultSet.next()).thenReturn(true, true, false);
        when(resultSet.getInt("album_id")).thenReturn(1, 2);
        when(resultSet.getInt("artist_id")).thenReturn(1, 2);
        when(resultSet.getString("album_title")).thenReturn("1989", "1989 Deluxe");
        when(resultSet.getDate("release_date")).thenReturn(null, null);
        when(resultSet.getString("description")).thenReturn("First album", "Second album");

        List<Album> albums = albumDao.searchAlbumsByTitle("1989");

        assertEquals(2, albums.size());
        assertTrue(albums.get(0).albumTitle().contains("1989"));
        assertTrue(albums.get(1).albumTitle().contains("1989"));
        verify(statement).setString(1, "%1989%");
        verify(connector).freeConnection();
    }

    @Test
    void searchAlbumsByTitleReturnsEmptyWhenNoMatchesExist() throws SQLException {
        when(resultSet.next()).thenReturn(false);

        List<Album> albums = albumDao.searchAlbumsByTitle("Unknown Album");

        assertTrue(albums.isEmpty());
        verify(connector).freeConnection();
    }

    @Test
    void searchAlbumsByTitleReturnsEmptyForBlankOrNullInput() {
        assertTrue(albumDao.searchAlbumsByTitle("").isEmpty());
        assertTrue(albumDao.searchAlbumsByTitle("   ").isEmpty());
        assertTrue(albumDao.searchAlbumsByTitle(null).isEmpty());

        verify(connector, never()).getConnection();
    }

    @Test
    void returnsEmptyListWhenDatabaseConnectionIsUnavailable() {
        when(connector.getConnection()).thenReturn(null);

        List<Album> albums = albumDao.getAlbumsByArtistId(1);

        assertNotNull(albums);
        assertTrue(albums.isEmpty());
        verify(connector, never()).freeConnection();
    }

    @Test
    void getAlbumByIdReturnsEmptyWhenDatabaseConnectionIsUnavailable() {
        when(connector.getConnection()).thenReturn(null);

        Optional<Album> album = albumDao.getAlbumById(1);

        assertTrue(album.isEmpty());
        verify(connector, never()).freeConnection();
    }


    @Test
    void returnsEmptyListWhenDatabaseQueryFails() throws SQLException {
        when(connection.prepareStatement(anyString()))
                .thenThrow(new SQLException("Database error"));

        List<Album> albums = albumDao.getAlbumsByArtistId(1);

        assertNotNull(albums);
        assertTrue(albums.isEmpty());
        verify(connector).freeConnection();
    }

}
