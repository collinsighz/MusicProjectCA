
package persistence;

import entities.Genre;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for GenreDaoImpl using mocked database connections.
 *
 * @author Niharika Madan
 */
class GenreDaoTest {

    private Connector connector;
    private Connection connection;
    private PreparedStatement statement;
    private ResultSet resultSet;
    private GenreDao genreDao;

    @BeforeEach
    void setUp() throws SQLException {
        connector = mock(Connector.class);
        connection = mock(Connection.class);
        statement = mock(PreparedStatement.class);
        resultSet = mock(ResultSet.class);

        when(connector.getConnection()).thenReturn(connection);
        when(connection.prepareStatement(anyString())).thenReturn(statement);
        when(statement.executeQuery()).thenReturn(resultSet);

        genreDao = new GenreDaoImpl(connector);
    }

    @Test
    void getAllGenresReturnsMultipleGenres() throws SQLException {
        when(resultSet.next()).thenReturn(true, true, true, false);
        when(resultSet.getInt("genre_id")).thenReturn(1, 2, 3);
        when(resultSet.getString("genre_name"))
                .thenReturn("Jazz", "Pop", "Rock");

        List<Genre> genres = genreDao.getAllGenres();

        assertEquals(3, genres.size());
        assertEquals("Jazz", genres.get(0).genreName());
        assertEquals("Pop", genres.get(1).genreName());
        assertEquals("Rock", genres.get(2).genreName());
        verify(connector).freeConnection();
    }

    @Test
    void getAllGenresReturnsEmptyListWhenNoGenresExist() throws SQLException {
        when(resultSet.next()).thenReturn(false);

        List<Genre> genres = genreDao.getAllGenres();

        assertNotNull(genres);
        assertTrue(genres.isEmpty());
        verify(connector).freeConnection();
    }

    @Test
    void getGenreByIdReturnsGenreWhenFound() throws SQLException {
        when(resultSet.next()).thenReturn(true);
        when(resultSet.getInt("genre_id")).thenReturn(1);
        when(resultSet.getString("genre_name")).thenReturn("Pop");

        Optional<Genre> genre = genreDao.getGenreById(1);

        assertTrue(genre.isPresent());
        assertEquals(1, genre.get().genreId());
        assertEquals("Pop", genre.get().genreName());
        verify(statement).setInt(1, 1);
        verify(connector).freeConnection();
    }

    @Test
    void getGenreByIdReturnsEmptyWhenGenreDoesNotExist() throws SQLException {
        when(resultSet.next()).thenReturn(false);

        Optional<Genre> genre = genreDao.getGenreById(999);

        assertTrue(genre.isEmpty());
        verify(connector).freeConnection();
    }

    @Test
    void searchGenresByNameReturnsMultipleMatches() throws SQLException {
        when(resultSet.next()).thenReturn(true, true, false);
        when(resultSet.getInt("genre_id")).thenReturn(1, 2);
        when(resultSet.getString("genre_name"))
                .thenReturn("Rock", "Rock and Roll");

        List<Genre> genres = genreDao.searchGenresByName("Rock");

        assertEquals(2, genres.size());
        assertEquals("Rock", genres.get(0).genreName());
        assertEquals("Rock and Roll", genres.get(1).genreName());
        verify(statement).setString(1, "%Rock%");
        verify(connector).freeConnection();
    }

    @Test
    void searchGenresByNameReturnsEmptyWhenNoMatchesExist() throws SQLException {
        when(resultSet.next()).thenReturn(false);

        List<Genre> genres = genreDao.searchGenresByName("Classical");

        assertTrue(genres.isEmpty());
        verify(connector).freeConnection();
    }

    @Test
    void searchGenresByNameReturnsEmptyForBlankOrNullInput() {
        assertTrue(genreDao.searchGenresByName("").isEmpty());
        assertTrue(genreDao.searchGenresByName("   ").isEmpty());
        assertTrue(genreDao.searchGenresByName(null).isEmpty());

        verify(connector, never()).getConnection();
    }

    @Test
    void returnsEmptyListWhenDatabaseConnectionIsUnavailable() {
        when(connector.getConnection()).thenReturn(null);

        List<Genre> genres = genreDao.getAllGenres();

        assertNotNull(genres);
        assertTrue(genres.isEmpty());
        verify(connector, never()).freeConnection();
    }

    @Test
    void getGenreByIdReturnsEmptyWhenDatabaseConnectionIsUnavailable() {
        when(connector.getConnection()).thenReturn(null);

        Optional<Genre> genre = genreDao.getGenreById(1);

        assertTrue(genre.isEmpty());
        verify(connector, never()).freeConnection();
    }


    @Test
    void returnsEmptyListWhenDatabaseQueryFails() throws SQLException {
        when(connection.prepareStatement(anyString()))
                .thenThrow(new SQLException("Database error"));

        List<Genre> genres = genreDao.getAllGenres();

        assertNotNull(genres);
        assertTrue(genres.isEmpty());
        verify(connector).freeConnection();
    }

}
