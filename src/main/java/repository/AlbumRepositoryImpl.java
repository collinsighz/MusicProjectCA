
package repository;

import entities.Album;
import persistence.AlbumDao;

import java.util.List;
import java.util.Optional;

/**
 * Implements album retrieval and search business logic.
 *
 * @author Niharika Madan
 */
public class AlbumRepositoryImpl implements AlbumRepository {

    private final AlbumDao albumDao;

    /**
     * Creates an album repository using the supplied DAO.
     *
     * @param albumDao the album data access object
     * @throws IllegalArgumentException if albumDao is null
     */
    public AlbumRepositoryImpl(AlbumDao albumDao) {
        if (albumDao == null) {
            throw new IllegalArgumentException("AlbumDao cannot be null");
        }

        this.albumDao = albumDao;
    }

    /**
     * Retrieves albums belonging to a particular artist.
     *
     * @param artistId the artist ID
     * @return albums belonging to the artist
     * @throws IllegalArgumentException if artistId is not positive
     */
    @Override
    public List<Album> getAlbumsByArtistId(int artistId) {
        if (artistId <= 0) {
            throw new IllegalArgumentException("Artist ID must be greater than zero");
        }

        return albumDao.getAlbumsByArtistId(artistId);
    }

    /**
     * Finds an album using its ID.
     *
     * @param albumId the album ID
     * @return the album if found, otherwise empty
     * @throws IllegalArgumentException if albumId is not positive
     */
    @Override
    public Optional<Album> getAlbumById(int albumId) {
        if (albumId <= 0) {
            throw new IllegalArgumentException("Album ID must be greater than zero");
        }

        return albumDao.getAlbumById(albumId);
    }

    /**
     * Searches for albums by title.
     *
     * @param title the title text to search for
     * @return matching albums, or an empty list for blank input
     */
    @Override
    public List<Album> searchAlbumsByTitle(String title) {
        if (title == null || title.isBlank()) {
            return List.of();
        }

        return albumDao.searchAlbumsByTitle(title.trim());
    }
}
