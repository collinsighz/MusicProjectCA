
package persistence;

import entities.Genre;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * MySQL implementation of GenreDao.
 *
 * @author Niharika Madan
 */
public class GenreDaoImpl implements GenreDao {

    private final Connector connector;

    /**
     * Creates a genre DAO using the supplied database connector.
     *
     * @param connector the database connector
     */
    public GenreDaoImpl(Connector connector) {
        this.connector = connector;
    }

    /**
     * Retrieves all genres ordered by name.
     *
     * @return a list of genres, or an empty list if none exist
     */
    @Override
    public List<Genre> getAllGenres() {
        List<Genre> genres = new ArrayList<>();

        String sql = "SELECT genre_id, genre_name FROM genres ORDER BY genre_name";

        Connection connection = connector.getConnection();

        if (connection == null) {
            System.out.println("Could not connect to the database.");
            return genres;
        }

        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                genres.add(mapGenre(resultSet));
            }

        } catch (SQLException e) {
            System.out.println("Could not retrieve genres: " + e.getMessage());

        } finally {
            connector.freeConnection();
        }

        return genres;
    }

    /**
     * Finds a genre using its unique ID.
     *
     * @param genreId the genre ID
     * @return an Optional containing the genre if found, otherwise empty
     */
    @Override
    public Optional<Genre> getGenreById(int genreId) {
        String sql = "SELECT genre_id, genre_name FROM genres WHERE genre_id = ?";

        Connection connection = connector.getConnection();

        if (connection == null) {
            System.out.println("Could not connect to the database.");
            return Optional.empty();
        }

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, genreId);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapGenre(resultSet));
                }

                return Optional.empty();
            }

        } catch (SQLException e) {
            System.out.println("Could not retrieve genre: " + e.getMessage());
            return Optional.empty();

        } finally {
            connector.freeConnection();
        }
    }

    /**
     * Searches for genres whose names contain the supplied text.
     *
     * @param genreName the text to search for
     * @return a list of matching genres, or an empty list if no matches exist
     */
    @Override
    public List<Genre> searchGenresByName(String genreName) {
        List<Genre> genres = new ArrayList<>();

        if (genreName == null || genreName.isBlank()) {
            return genres;
        }

        String sql = "SELECT genre_id, genre_name FROM genres "
                + "WHERE genre_name LIKE ? ORDER BY genre_name";

        Connection connection = connector.getConnection();

        if (connection == null) {
            System.out.println("Could not connect to the database.");
            return genres;
        }

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, "%" + genreName.trim() + "%");

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    genres.add(mapGenre(resultSet));
                }
            }

        } catch (SQLException e) {
            System.out.println("Could not search genres: " + e.getMessage());

        } finally {
            connector.freeConnection();
        }

        return genres;
    }

    /**
     * Converts a database row into a Genre record.
     *
     * @param resultSet the current database row
     * @return the genre represented by the database row
     * @throws SQLException if a database value cannot be read
     */
    private Genre mapGenre(ResultSet resultSet) throws SQLException {
        return new Genre(
                resultSet.getInt("genre_id"),
                resultSet.getString("genre_name")
        );
    }
}
