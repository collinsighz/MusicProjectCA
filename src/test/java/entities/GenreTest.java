
package entities;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GenreTest {

    @Test
    void equalsUsesGenreIdOnly() {
        Genre first = new Genre(1, "Pop");
        Genre second = new Genre(1, "Different name");

        assertEquals(first, second);
    }

    @Test
    void equalsReturnsFalseForDifferentGenreIds() {
        Genre first = new Genre(1, "Pop");
        Genre second = new Genre(2, "Pop");

        assertNotEquals(first, second);
    }

    @Test
    void equalsHandlesNullAndDifferentObjectTypes() {
        Genre genre = new Genre(1, "Pop");

        assertNotEquals(null, genre);
        assertNotEquals("Pop", genre);
    }

    @Test
    void hashCodeUsesGenreId() {
        Genre first = new Genre(1, "Pop");
        Genre second = new Genre(1, "Rock");

        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void deepEqualsComparesAllGenreFields() {
        Genre first = new Genre(1, "Pop");
        Genre second = new Genre(1, "Pop");

        assertTrue(first.deepEquals(second));
    }

    @Test
    void deepEqualsReturnsFalseWhenGenreNameDiffers() {
        Genre first = new Genre(1, "Pop");
        Genre second = new Genre(1, "Rock");

        assertFalse(first.deepEquals(second));
    }

    @Test
    void deepEqualsReturnsFalseWhenGenreIdDiffers() {
        Genre first = new Genre(1, "Pop");
        Genre second = new Genre(2, "Pop");

        assertFalse(first.deepEquals(second));
    }

    @Test
    void deepEqualsReturnsFalseForNull() {
        Genre genre = new Genre(1, "Pop");

        assertFalse(genre.deepEquals(null));
    }
}
