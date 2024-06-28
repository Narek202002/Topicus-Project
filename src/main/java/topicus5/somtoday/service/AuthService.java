package topicus5.somtoday.service;

import java.sql.SQLException;
import java.util.UUID;
import topicus5.somtoday.dao.UserDAO;
import topicus5.somtoday.model.User;
/**
 * Authentication service.
 */
public class AuthService {

    /**
     * Authenticate a user.
     * @param email the email
     * @param password the password
     * @param role the role
     * @return true if the user is authenticated, false otherwise
     * @throws SQLException if an SQL exception occurs
     */
    public boolean authenticate(String email, String password, String role) throws SQLException {
        User user = UserDAO.INSTANCE.findUserByEmail(email, role);
        Hasher hasher = new Hasher();
        System.out.println("Comparing " + hasher.hash(password) + " to " + user.getPassword());
        return user != null && hasher.hash(password).equals(user.getPassword());
    }

    /**
     * Generate a token.
     * @param email the email
     * @param role the role
     * @return the token
     */
    public String generateToken(String email, String role) {
        String token = email + ":" + UUID.randomUUID().toString() + ":" + role;
        return token;
    }

    /**
     * Validate a token.
     * @param token the token
     * @return true if the token is valid, false otherwise
     */
    public boolean validateToken(String token) {
        return token != null;
    }

    public String getRoleFromToken(String token) {
        if (validateToken(token)) {
            return token.split(":")[2];
        }
        return null;
    }

    /**
     * Get the email from a token.
     * @param token the token
     * @return the email
     */
    public String getEmailFromToken(String token) {
        if (validateToken(token)) {
            return token.split(":")[0];
        }
        return null;
    }

    /**
     * Register a user.
     * @param firstName the first name
     * @param lastName the last name
     * @param email the email
     * @param password the password
     * @param role the role
     * @return true if the user is registered, false otherwise
     */
    public boolean registerUser(String firstName, String lastName, String email, String password, String role) {
        try {
            Hasher hasher = new Hasher();
            UserDAO.INSTANCE.insertUser(firstName, lastName, email, hasher.hash(password), role);
            return true;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
