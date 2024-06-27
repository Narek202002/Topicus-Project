package topicus5.somtoday.service;

import java.sql.SQLException;
import java.util.UUID;
import topicus5.somtoday.dao.UserDAO;
import topicus5.somtoday.model.User;

public class AuthService {

    public boolean authenticate(String email, String password, String role) throws SQLException {
        User user = UserDAO.INSTANCE.findUserByEmail(email, role);
        Hasher hasher = new Hasher();
        System.out.println("Comparing " + hasher.hash(password) + " to " + user.getPassword());
        return user != null && hasher.hash(password).equals(user.getPassword());
    }

    public String generateToken(String email, String role) {
        String token = email + ":" + UUID.randomUUID().toString() + ":" + role;
        return token;
    }

    public boolean validateToken(String token) {
        return token != null;
    }

    public String getRoleFromToken(String token) {
        if (validateToken(token)) {
            return token.split(":")[2];
        }
        return null;
    }

    public String getEmailFromToken(String token) {
        if (validateToken(token)) {
            return token.split(":")[0];
        }
        return null;
    }

    public boolean registerUser(String firstName, String lastName, String email, String password, String role) {
        try {
            Hasher hasher = new Hasher();
            UserDAO.INSTANCE.insertUser(firstName, lastName, email, hasher.hash(password), role);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
