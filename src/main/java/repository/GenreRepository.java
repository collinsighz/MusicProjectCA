
package repository;

import entities.Genre;

import java.util.List;
import java.util.Optional;

/**
 * Defines the operations available for retrieving and searching genres.
 *
 * @author Niharika Madan
 */
public interface GenreRepository {

    /**
     * Retrieves all genres from the music library.
     *
     * @return all genres, or an empty list if none exist
     */
    List<Genre> getAllGenres();

    /**
     * Finds a genre using its unique ID.
     *
     * @param genreId the genre ID; must be greater than zero
     * @return an Optional containing the genre, or empty if not found
     * @throws IllegalArgumentException if genreId is not positive
     */
    Optional<Genre> getGenreById(int genreId);

    /**
     * Searches for genres whose names contain the supplied text.
     *
     * @param genreName the genre name text to search for
     * @return matching genres, or an empty list if the text is blank
     *         or no genres match
     */
    List<Genre> searchGenresByName(String genreName);
}
