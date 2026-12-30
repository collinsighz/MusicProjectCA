
package persistence;

import entities.Album;

import java.util.List;
import java.util.Optional;

/**
 * Defines database operations for albums.
 *
 * @author Niharika Madan
 */
public interface AlbumDao {

    /**
     * Retrieves albums belonging to a particular artist.
     *
     * @param artistId the artist ID
     * @return a list of albums by the artist, or an empty list if none exist
     */
    List<Album> getAlbumsByArtistId(int artistId);

    /**
     * Finds an album by its ID.
     *
     * @param albumId the album ID
     * @return an Optional containing the album if found, otherwise empty
     */
    Optional<Album> getAlbumById(int albumId);

    /**
     * Searches for albums whose titles contain the supplied text.
     *
     * @param title the text to search for in album titles
     * @return a list of matching albums, or an empty list if no matches exist
     */
    List<Album> searchAlbumsByTitle(String title);
}
