package topicus5.somtoday.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import topicus5.somtoday.model.User;
import topicus5.somtoday.util.DatabaseUtil;

public enum UserDAO {
    INSTANCE;
    public User findUserByEmail(String email) {
        try (Connection connection = DatabaseUtil.getConnection()) {
            String query = "SELECT * FROM somtoday.person WHERE email = ?";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setString(1, email);
                try (ResultSet rs = statement.executeQuery()) {
                    if (rs.next()) {
                        User user = new User();
                        user.setUsername(rs.getString("email"));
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
}
