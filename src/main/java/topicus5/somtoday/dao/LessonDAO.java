package topicus5.somtoday.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import topicus5.somtoday.model.Lesson;
import topicus5.somtoday.util.DatabaseUtil;
import java.sql.Date;
import java.sql.Time;

/**
 * Lesson Data Access Object.
 */
public enum LessonDAO {



    INSTANCE;

    Connection connection;

    public void setConnection(Connection connection) {
        this.connection = connection;
    }

    /**
     * Get all lessons for a class.
     *
     * @param class_id the class id
     * @return a list of lessons
     */
    public List<Lesson> getLessonsForClass(int class_id) {
        List<Lesson> lessons = new ArrayList<>();
        try(Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query = "SELECT * FROM somtoday.lesson WHERE class_id = ?;";
            try(PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setInt(1, class_id);
                try(ResultSet rs = statement.executeQuery()) {
                    while(rs.next()) {
                        Lesson l = new Lesson();
                        l.setId(rs.getInt("id"));
                        l.setClass_id(rs.getInt("class_id"));
                        l.setDate(rs.getDate("date"));
                        l.setStart_time(rs.getTime("start_time"));
                        l.setDuration(rs.getInt("duration"));
                        lessons.add(l);
                    }
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } catch(SQLException e) {
            throw new RuntimeException(e);
        }
        return lessons;
    }

    /**
     * Add a lesson to the database.
     *
     * @param lesson the lesson object
     */
    public void addLesson(Lesson lesson) {
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            int class_id = lesson.getClass_id();
            Date date = lesson.getDate();
            Time start_time = lesson.getStart_time();
            int duration = lesson.getDuration();
            String query =
                    "INSERT INTO somtoday.lesson (class_id, date, start_time, duration) VALUES (?, ?, ?, ?);";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setInt(1, class_id);
                statement.setDate(2, date);
                statement.setTime(3, start_time);
                statement.setInt(4, duration);
                statement.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Delete a lesson from the database.
     *
     * @param lessonId the lesson id
     */
    public void deleteLesson(int lessonId) {
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query = "DELETE FROM somtoday.lesson WHERE id = ?;";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setInt(1, lessonId);
                statement.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Get all lessons for a student.
     *
     * @param studentId the student id
     * @return a list of lessons
     */
    public List<Lesson> getLessonsForStudent(int studentId) {
        List<Lesson> lessons = new ArrayList<>();
        try(Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query = "SELECT l.*, c.name AS class_name " + "FROM somtoday.lesson l " +
                    "JOIN somtoday.class c ON l.class_id = c.class_id " +
                    "WHERE l.class_id IN (SELECT cs.class_id " +
                    "FROM somtoday.classes_and_students cs " +
                    "WHERE cs.student_id = ?);";
            try(PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setInt(1, studentId);
                try(ResultSet rs = statement.executeQuery()) {
                    while(rs.next()) {
                        Lesson l = new Lesson();
                        l.setId(rs.getInt("id"));
                        l.setClassName(rs.getString("class_name"));
                        l.setClass_id(rs.getInt("class_id"));
                        l.setDate(rs.getDate("date"));
                        l.setStart_time(rs.getTime("start_time"));
                        l.setDuration(rs.getInt("duration"));
                        lessons.add(l);
                    }
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } catch(SQLException e) {
            throw new RuntimeException(e);
        }
        return lessons;
    }

    /**
     * Get all lessons for a teacher.
     *
     * @param teacherId the teacher id
     * @return a list of lessons
     */
    public List<Lesson> getLessonsForTeacher(int teacherId) {
        List<Lesson> lessons = new ArrayList<>();
        try(Connection connection = DatabaseUtil.getConnection()) {
            String query = "SELECT l.*, c.name AS class_name " + "FROM somtoday.lesson l " +
                    "JOIN somtoday.class c ON l.class_id = c.class_id " +
                    "WHERE c.teacher_id = ?;";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setInt(1, teacherId);
                try(ResultSet rs = statement.executeQuery()) {
                    while(rs.next()) {
                        Lesson l = new Lesson();
                        l.setId(rs.getInt("id"));
                        l.setClassName(rs.getString("class_name"));
                        l.setClass_id(rs.getInt("class_id"));
                        l.setDate(rs.getDate("date"));
                        l.setStart_time(rs.getTime("start_time"));
                        l.setDuration(rs.getInt("duration"));
                        lessons.add(l);
                    }
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } catch(SQLException e) {
            throw new RuntimeException(e);
        }
        return lessons;
    }
}
