
package entities;

import java.sql.Date;
import java.util.Objects;

/**
 * Represents an album in the music library.
 *
 * @param albumId the unique album ID
 * @param artistId the ID of the artist
 * @param albumTitle the album title
 * @param releaseDate the album release date
 * @param description the album description
 * @author Niharika Madan
 */
public record Album(
        int albumId,
        int artistId,
        String albumTitle,
        Date releaseDate,
        String description
) {

    /**
     * Compares albums using their unique album ID.
     *
     * @param obj the object to compare
     * @return true if both objects have the same album ID
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Album other)) {
            return false;
        }

        return albumId == other.albumId;
    }

    /**
     * Generates a hash code using the album ID.
     *
     * @return the hash code of the album ID
     */
    @Override
    public int hashCode() {
        return Integer.hashCode(albumId);
    }

    /**
     * Compares all album fields.
     *
     * @param other the album to compare
     * @return true if all album fields match
     */
    public boolean deepEquals(Album other) {
        if (other == null) {
            return false;
        }

        return albumId == other.albumId
                && artistId == other.artistId
                && Objects.equals(albumTitle, other.albumTitle)
                && Objects.equals(releaseDate, other.releaseDate)
                && Objects.equals(description, other.description);
    }
}
