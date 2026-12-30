
package repository;

import entities.Genre;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import persistence.GenreDao;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GenreRepositoryTest {

    private GenreDao genreDao;
    private GenreRepository genreRepository;

    @BeforeEach
    void setUp() {
        genreDao = mock(GenreDao.class);
        genreRepository = new GenreRepositoryImpl(genreDao);
    }

    @Test
    void constructorRejectsNullDao() {
        assertThrows(IllegalArgumentException.class,
                () -> new GenreRepositoryImpl(null));
    }

    @Test
    void getAllGenresReturnsGenres() {
        List<Genre> genres = List.of(
                new Genre(1, "Pop"),
                new Genre(2, "Rock")
        );

        when(genreDao.getAllGenres()).thenReturn(genres);

        List<Genre> result = genreRepository.getAllGenres();

        assertEquals(2, result.size());
        assertTrue(genres.get(0).deepEquals(result.get(0)));
        assertTrue(genres.get(1).deepEquals(result.get(1)));
        verify(genreDao).getAllGenres();
    }

    @Test
    void getAllGenresReturnsEmptyListWhenNoGenresExist() {
        when(genreDao.getAllGenres()).thenReturn(List.of());

        assertTrue(genreRepository.getAllGenres().isEmpty());
    }

    @Test
    void getGenreByIdReturnsGenreWhenFound() {
        Genre genre = new Genre(1, "Pop");

        when(genreDao.getGenreById(1)).thenReturn(Optional.of(genre));

        Optional<Genre> result = genreRepository.getGenreById(1);

        assertTrue(result.isPresent());
        assertTrue(genre.deepEquals(result.get()));
    }

    @Test
    void getGenreByIdReturnsEmptyWhenNotFound() {
        when(genreDao.getGenreById(99)).thenReturn(Optional.empty());

        assertTrue(genreRepository.getGenreById(99).isEmpty());
    }

    @Test
    void getGenreByIdRejectsInvalidId() {
        assertThrows(IllegalArgumentException.class,
                () -> genreRepository.getGenreById(0));

        verifyNoInteractions(genreDao);
    }

    @Test
    void searchGenresByNameReturnsMatches() {
        List<Genre> genres = List.of(
                new Genre(1, "Pop"),
                new Genre(2, "Pop Rock")
        );

        when(genreDao.searchGenresByName("Pop")).thenReturn(genres);

        List<Genre> result = genreRepository.searchGenresByName(" Pop ");

        assertEquals(2, result.size());
        assertTrue(genres.get(0).deepEquals(result.get(0)));
        assertTrue(genres.get(1).deepEquals(result.get(1)));
        verify(genreDao).searchGenresByName("Pop");
    }

    @Test
    void searchGenresByNameReturnsEmptyWhenNoMatchesExist() {
        when(genreDao.searchGenresByName("Unknown")).thenReturn(List.of());

        assertTrue(genreRepository.searchGenresByName("Unknown").isEmpty());
    }

    @Test
    void searchGenresByNameReturnsEmptyForNullOrBlankInput() {
        assertTrue(genreRepository.searchGenresByName(null).isEmpty());
        assertTrue(genreRepository.searchGenresByName("   ").isEmpty());

        verifyNoInteractions(genreDao);
    }
}
