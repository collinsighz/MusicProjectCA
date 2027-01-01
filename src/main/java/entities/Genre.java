
package entities;

import java.util.Objects;

/**
 * Represents a genre in the music library.
 *
 * @param genreId the unique genre ID
 * @param genreName the name of the genre
 * @author Niharika Madan
 */
public record Genre(int genreId, String genreName) {

    /**
     * Compares genres using their unique genre ID.
     *
     * @param obj the object to compare
     * @return true if both objects have the same genre ID
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Genre other)) {
            return false;
        }

        return genreId == other.genreId;
    }

    /**
     * Generates a hash code using the genre ID.
     *
     * @return the hash code of the genre ID
     */
    @Override
    public int hashCode() {
        return Integer.hashCode(genreId);
    }

    /**
     * Compares all genre fields.
     *
     * @param other the genre to compare
     * @return true if all genre fields match
     */
    public boolean deepEquals(Genre other) {
        return other != null
                && genreId == other.genreId
                && Objects.equals(genreName, other.genreName);
    }
}
