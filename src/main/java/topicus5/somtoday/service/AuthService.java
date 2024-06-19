package topicus5.somtoday.service;

import java.sql.SQLException;
import java.util.UUID;
import topicus5.somtoday.dao.UserDAO;
import topicus5.somtoday.model.User;

public class AuthService {


    public boolean authenticate(String email, String password) throws SQLException {
        User user = UserDAO.INSTANCE.findUserByEmail(email);
        Hasher hasher = new Hasher();
        System.out.println("Comparing " + hasher.hash(password) + " to " + user.getPassword());
        return user != null && hasher.hash(password).equals(user.getPassword());
    }

    public String generateToken() {
        return UUID.randomUUID().toString();
    }
}
