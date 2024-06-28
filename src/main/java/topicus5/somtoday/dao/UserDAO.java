package topicus5.somtoday.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import topicus5.somtoday.model.User;
import topicus5.somtoday.util.DatabaseUtil;
/**
 * User Data Access Object.
 */
public enum UserDAO {
    INSTANCE;

    Connection connection;

    public void setConnection(Connection connection) {
        this.connection = connection;
    }
    /**
     * Find a user by email.
     * @param email the email
     * @param role the role
     * @return the user
     */
    public User findUserByEmail(String email, String role) {
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query = "SELECT * FROM somtoday.person p, somtoday." +
                    role + "  WHERE email = ? AND " + role + "." +
                    role + "_id = p.id;";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setString(1, email);
                try (ResultSet rs = statement.executeQuery()) {
                    if (rs.next()) {
                        User user = new User();
                        user.setEmail(rs.getString("email"));
                        user.setPassword(rs.getString("password"));
                        return user;
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    /**
     * Get the id of a user by email.
     * @param email the email
     * @return the id
     */
    public int getId(String email) {
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query = "SELECT id FROM somtoday.person WHERE email = ?;";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setString(1, email);
                try (ResultSet rs = statement.executeQuery()) {
                    if (rs.next()) {
                        return rs.getInt("id");
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return -1;
    }

    /**
     * Insert a user into the database.
     * @param firstName the first name
     * @param lastName the last name
     * @param email the email
     * @param password the password
     * @param role the role
     */
    public void insertUser(String firstName, String lastName, String email, String password, String role) {
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query = "INSERT INTO somtoday.person (first_name, last_name, email, password) VALUES (?, ?, ?, ?);";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setString(1, firstName);
                statement.setString(2, lastName);
                statement.setString(3, email);
                statement.setString(4, password);
                statement.executeUpdate();
            }
            int id = getId(email);
            query = "INSERT INTO somtoday." + role + " (" + role + "_id) VALUES (?);";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setInt(1, id);
                statement.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Get a user from a name.
     * @param firstName the first name
     * @param lastName the last name
     * @return the user
     */
    public User getUserFromName(String firstName, String lastName) {
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query = "SELECT * FROM somtoday.person WHERE first_name = ? AND last_name = ?;";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setString(1, firstName);
                statement.setString(2, lastName);
                try (ResultSet rs = statement.executeQuery()) {
                    if (rs.next()) {
                        User user = new User();
                        user.setId(rs.getInt("id"));
                        user.setFirstName(rs.getString("first_name"));
                        user.setLastName(rs.getString("last_name"));
                        user.setEmail(rs.getString("email"));
                        return user;
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }
}
