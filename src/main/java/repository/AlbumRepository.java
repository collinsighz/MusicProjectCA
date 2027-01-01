
package repository;

import entities.Album;

import java.util.List;
import java.util.Optional;

/**
 * Defines the operations available for retrieving and searching albums.
 *
 * @author Niharika Madan
 */
public interface AlbumRepository {

    /**
     * Retrieves albums belonging to a particular artist.
     *
     * @param artistId the artist ID; must be greater than zero
     * @return a list of albums by the artist, or an empty list if none exist
     * @throws IllegalArgumentException if artistId is not positive
     */
    List<Album> getAlbumsByArtistId(int artistId);

    /**
     * Finds an album using its ID.
     *
     * @param albumId the album ID; must be greater than zero
     * @return an Optional containing the album, or empty if not found
     * @throws IllegalArgumentException if albumId is not positive
     */
    Optional<Album> getAlbumById(int albumId);

    /**
     * Searches for albums whose titles contain the supplied text.
     *
     * @param title the text to search for
     * @return matching albums, or an empty list if the text is blank or no
     *         albums match
     */
    List<Album> searchAlbumsByTitle(String title);
}
