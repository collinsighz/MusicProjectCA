
package entities;

import org.junit.jupiter.api.Test;

import java.sql.Date;

import static org.junit.jupiter.api.Assertions.*;

class AlbumTest {

    @Test
    void equalsUsesAlbumIdOnly() {
        Album first = new Album(
                1, 10, "1989", Date.valueOf("2014-10-27"), "Original album"
        );

        Album second = new Album(
                1, 20, "Different title", Date.valueOf("2020-01-01"), "Different description"
        );

        assertEquals(first, second);
    }

    @Test
    void equalsReturnsFalseForDifferentAlbumIds() {
        Album first = new Album(
                1, 10, "1989", Date.valueOf("2014-10-27"), "Album"
        );

        Album second = new Album(
                2, 10, "1989", Date.valueOf("2014-10-27"), "Album"
        );

        assertNotEquals(first, second);
    }

    @Test
    void equalsHandlesNullAndDifferentObjectTypes() {
        Album album = new Album(
                1, 10, "1989", Date.valueOf("2014-10-27"), "Album"
        );

        assertNotEquals(null, album);
        assertNotEquals("1989", album);
    }

    @Test
    void hashCodeUsesAlbumId() {
        Album first = new Album(
                1, 10, "1989", Date.valueOf("2014-10-27"), "Album"
        );

        Album second = new Album(
                1, 20, "Different title", Date.valueOf("2020-01-01"), "Description"
        );

        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void deepEqualsComparesAllAlbumFields() {
        Album first = new Album(
                1, 10, "1989", Date.valueOf("2014-10-27"), "Album"
        );

        Album second = new Album(
                1, 10, "1989", Date.valueOf("2014-10-27"), "Album"
        );

        assertTrue(first.deepEquals(second));
    }

    @Test
    void deepEqualsReturnsFalseWhenAnyFieldDiffers() {
        Album first = new Album(
                1, 10, "1989", Date.valueOf("2014-10-27"), "Album"
        );

        Album second = new Album(
                1, 10, "Reputation", Date.valueOf("2017-11-10"), "Different album"
        );

        assertFalse(first.deepEquals(second));
    }

    @Test
    void deepEqualsReturnsFalseForNull() {
        Album album = new Album(
                1, 10, "1989", Date.valueOf("2014-10-27"), "Album"
        );

        assertFalse(album.deepEquals(null));
    }
}
