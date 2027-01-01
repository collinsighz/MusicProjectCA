
package repository;

import entities.Album;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import persistence.AlbumDao;

import java.sql.Date;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AlbumRepositoryTest {

    private AlbumDao albumDao;
    private AlbumRepository albumRepository;

    @BeforeEach
    void setUp() {
        albumDao = mock(AlbumDao.class);
        albumRepository = new AlbumRepositoryImpl(albumDao);
    }

    @Test
    void constructorRejectsNullDao() {
        assertThrows(IllegalArgumentException.class,
                () -> new AlbumRepositoryImpl(null));
    }

    @Test
    void getAlbumsByArtistIdReturnsAlbums() {
        Album album = new Album(
                1, 10, "1989", Date.valueOf("2014-10-27"), "Album"
        );

        when(albumDao.getAlbumsByArtistId(10)).thenReturn(List.of(album));

        List<Album> result = albumRepository.getAlbumsByArtistId(10);

        assertEquals(1, result.size());
        assertTrue(album.deepEquals(result.get(0)));
        verify(albumDao).getAlbumsByArtistId(10);
    }

    @Test
    void getAlbumsByArtistIdReturnsEmptyListWhenNoAlbumsExist() {
        when(albumDao.getAlbumsByArtistId(10)).thenReturn(List.of());

        assertTrue(albumRepository.getAlbumsByArtistId(10).isEmpty());
    }

    @Test
    void getAlbumsByArtistIdRejectsInvalidId() {
        assertThrows(IllegalArgumentException.class,
                () -> albumRepository.getAlbumsByArtistId(0));

        verifyNoInteractions(albumDao);
    }

    @Test
    void getAlbumByIdReturnsAlbumWhenFound() {
        Album album = new Album(
                1, 10, "1989", Date.valueOf("2014-10-27"), "Album"
        );

        when(albumDao.getAlbumById(1)).thenReturn(Optional.of(album));

        Optional<Album> result = albumRepository.getAlbumById(1);

        assertTrue(result.isPresent());
        assertTrue(album.deepEquals(result.get()));
    }

    @Test
    void getAlbumByIdReturnsEmptyWhenNotFound() {
        when(albumDao.getAlbumById(99)).thenReturn(Optional.empty());

        assertTrue(albumRepository.getAlbumById(99).isEmpty());
    }

    @Test
    void getAlbumByIdRejectsInvalidId() {
        assertThrows(IllegalArgumentException.class,
                () -> albumRepository.getAlbumById(-1));

        verifyNoInteractions(albumDao);
    }

    @Test
    void searchAlbumsByTitleReturnsMatches() {
        Album album = new Album(
                1, 10, "1989", Date.valueOf("2014-10-27"), "Album"
        );

        when(albumDao.searchAlbumsByTitle("1989"))
                .thenReturn(List.of(album));

        List<Album> result = albumRepository.searchAlbumsByTitle(" 1989 ");

        assertEquals(1, result.size());
        assertTrue(album.deepEquals(result.get(0)));
        verify(albumDao).searchAlbumsByTitle("1989");
    }

    @Test
    void searchAlbumsByTitleReturnsEmptyWhenNoMatchesExist() {
        when(albumDao.searchAlbumsByTitle("unknown"))
                .thenReturn(List.of());

        assertTrue(albumRepository.searchAlbumsByTitle("unknown").isEmpty());
    }

    @Test
    void searchAlbumsByTitleReturnsEmptyForNullOrBlankInput() {
        assertTrue(albumRepository.searchAlbumsByTitle(null).isEmpty());
        assertTrue(albumRepository.searchAlbumsByTitle("   ").isEmpty());

        verifyNoInteractions(albumDao);
    }
}
