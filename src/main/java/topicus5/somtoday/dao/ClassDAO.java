package topicus5.somtoday.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import topicus5.somtoday.model.Class;
import topicus5.somtoday.util.DatabaseUtil;

public enum ClassDAO {
    INSTANCE;

    /**
     * Get all classes for a teacher.
     * @param teacherId the teacher id
     * @return a list of classes
     */
    public List<Class> getClassesForTeacher(int teacherId) {
        try (Connection connection = DatabaseUtil.getConnection()) {
            String query = "SELECT * FROM somtoday.class WHERE teacher_id = ?;";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setInt(1, teacherId);
                try (ResultSet rs = statement.executeQuery()) {
                    List<Class> classes = new ArrayList<>();
                    while (rs.next()) {
                        Class c = new Class();
                        c.setId(rs.getInt("class_id"));
                        c.setName(rs.getString("name"));
                        c.setTeacher_id(rs.getInt("teacher_id"));
                        classes.add(c);
                    }
                    return classes;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
