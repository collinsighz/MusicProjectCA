
package repository;

import entities.Genre;
import persistence.GenreDao;

import java.util.List;
import java.util.Optional;

/**
 * Implements genre retrieval and search business logic.
 *
 * @author Niharika Madan
 */
public class GenreRepositoryImpl implements GenreRepository {

    private final GenreDao genreDao;

    /**
     * Creates a genre repository using the supplied DAO.
     *
     * @param genreDao the genre data access object
     * @throws IllegalArgumentException if genreDao is null
     */
    public GenreRepositoryImpl(GenreDao genreDao) {
        if (genreDao == null) {
            throw new IllegalArgumentException("GenreDao cannot be null");
        }

        this.genreDao = genreDao;
    }

    /**
     * Retrieves all genres from the music library.
     *
     * @return all available genres
     */
    @Override
    public List<Genre> getAllGenres() {
        return genreDao.getAllGenres();
    }

    /**
     * Finds a genre using its unique ID.
     *
     * @param genreId the genre ID
     * @return the genre if found, otherwise empty
     * @throws IllegalArgumentException if genreId is not positive
     */
    @Override
    public Optional<Genre> getGenreById(int genreId) {
        if (genreId <= 0) {
            throw new IllegalArgumentException("Genre ID must be greater than zero");
        }

        return genreDao.getGenreById(genreId);
    }

    /**
     * Searches for genres by name.
     *
     * @param genreName the genre name text to search for
     * @return matching genres, or an empty list for blank input
     */
    @Override
    public List<Genre> searchGenresByName(String genreName) {
        if (genreName == null || genreName.isBlank()) {
            return List.of();
        }

        return genreDao.searchGenresByName(genreName.trim());
    }
}
