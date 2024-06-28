package topicus5.somtoday.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import topicus5.somtoday.model.Class;
import topicus5.somtoday.model.User;
import topicus5.somtoday.util.DatabaseUtil;
/**
 * Class Data Access Object.
 */
public enum ClassDAO {
    INSTANCE;

    /**
     * Get all classes for a teacher.
     *
     * @param teacherId the teacher id
     * @return a list of classes
     */

    private Connection connection;

    public void setConnection(Connection connection) {
        this.connection = connection;
    }

    public List<Class> getClassesForTeacher(int teacherId) {
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query = "SELECT * FROM somtoday.class WHERE teacher_id = ?;";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setInt(1, teacherId);
                try (ResultSet rs = statement.executeQuery()) {
                    List<Class> classes = new ArrayList<>();
                    while (rs.next()) {
                        Class c = new Class();
                        c.setId(rs.getInt("class_id"));
                        c.setName(rs.getString("name"));
                        c.setTeacher_id(rs.getInt("teacher_id"));
                        c.setStudents(getStudentsForClass(rs.getInt("class_id")));
                        classes.add(c);
                    }
                    return classes;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Get all students for a class.
     *
     * @param classId the class id
     * @return a list of students
     */
    public List<User> getStudentsForClass(int classId) {
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query = "SELECT * FROM somtoday.person p, somtoday.classes_and_students cs " +
                    "WHERE class_id = ? AND p.id = cs.student_id";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setInt(1, classId);
                try (ResultSet rs = statement.executeQuery()) {
                    List<User> users = new ArrayList<>();
                    while (rs.next()) {
                        User user = new User();
                        user.setId(rs.getInt("id"));
                        user.setFirstName(rs.getString("first_name"));
                        user.setLastName(rs.getString("last_name"));
                        user.setEmail(rs.getString("email"));
                        users.add(user);
                    }
                    return users;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Create a class.
     *
     * @param c the class
     * @return the class
     */
    public Class createClass(Class c) {
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query = "INSERT INTO somtoday.class (name, teacher_id) VALUES (?, ?);";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setString(1, c.getName());
                statement.setInt(2, c.getTeacher_id());
                statement.executeUpdate();
                return c;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Delete a class.
     *
     * @param id the class id
     */
    public void deleteClass(int id) {
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query = "DELETE FROM somtoday.class WHERE class_id = ?;";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setInt(1, id);
                statement.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Get a class from an id.
     *
     * @param id the class id
     * @return the class
     */
    public Class getClassFromId(int id) {
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query = "SELECT * FROM somtoday.class WHERE class_id = ?;";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setInt(1, id);
                try (ResultSet rs = statement.executeQuery()) {
                    Class c = new Class();
                    if (rs.next()) {
                        c.setId(rs.getInt("class_id"));
                        c.setName(rs.getString("name"));
                        c.setTeacher_id(rs.getInt("teacher_id"));
                        c.setStudents(getStudentsForClass(rs.getInt("class_id")));
                        return c;
                    }
                    return null;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Add a student to a class.
     *
     * @param classId the class id
     * @param studentId the student id
     */
    public void addStudentToClass(int classId, int studentId) {
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query = "INSERT INTO somtoday.classes_and_students (class_id, student_id) VALUES (?, ?);";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setInt(1, classId);
                statement.setInt(2, studentId);
                statement.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Remove a student from a class.
     *
     * @param classId the class id
     * @param studentId the student id
     */
    public void removeStudentFromClass(int classId, int studentId) {
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query = "DELETE FROM somtoday.classes_and_students WHERE class_id = ? AND student_id = ?;";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setInt(1, classId);
                statement.setInt(2, studentId);
                statement.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
