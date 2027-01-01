
package persistence;

import entities.Genre;

import java.util.List;
import java.util.Optional;

/**
 * Defines database operations for music genres.
 *
 * @author Niharika Madan
 */
public interface GenreDao {

    /**
     * Retrieves all genres from the database.
     *
     * @return a list of genres, or an empty list if none exist
     */
    List<Genre> getAllGenres();

    /**
     * Finds a genre using its unique ID.
     *
     * @param genreId the genre ID
     * @return an Optional containing the genre if found, otherwise empty
     */
    Optional<Genre> getGenreById(int genreId);

    /**
     * Searches for genres whose names contain the supplied text.
     *
     * @param genreName the text to search for
     * @return a list of matching genres, or an empty list if no matches exist
     */
    List<Genre> searchGenresByName(String genreName);
}
