package topicus5.somtoday.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import topicus5.somtoday.model.Homework;
import topicus5.somtoday.util.DatabaseUtil;

import static java.lang.Math.abs;
/**
 * Homework Data Access Object.
 */
public enum HomeworkDAO {
    INSTANCE;

    Connection connection;
    /**
     * Set the connection.
     * @param connection the connection
     */
    public void setConnection(Connection connection) {
        this.connection = connection;
    }

    /**
     * Find a homework by id.
     *
     * @param id the id
     * @return the homework
     */
    public Homework findHomeworkByID(int id) {

        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {

            String query = "SELECT * FROM somtoday.homework WHERE id = ?";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setInt(1, id);
                try (ResultSet rs = statement.executeQuery()) {
                    if (rs.next()) {
                        Homework homework = new Homework();
                        homework.setDue_date(rs.getDate("due_date"));
                        homework.setId(rs.getInt("id"));
                        homework.setDescription(rs.getString("description"));
                        homework.setTime_indication(
                                Integer.parseInt(rs.getString("time_indication")));
                        homework.setIs_cuttable(rs.getBoolean("is_cuttable"));
                        return homework;

                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    /**
     * Add a homework to the database.
     *
     * @param homework the homework object
     */
    public void addHomework(Homework homework) {
        homework.setId(generateHomeworkId());
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query =
                    "INSERT INTO somtoday.homework ( description, time_indication, is_cuttable, due_date, class_id, id) VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setString(1, homework.getDescription());
                statement.setInt(2, homework.getTime_indication());
                statement.setBoolean(3, homework.Iscuttable());
                statement.setDate(4, homework.getDue_date());
                statement.setInt(5, homework.getClass_id());
                statement.setInt(6, homework.getId());
                statement.executeUpdate();
                assignHomeworkToStudents(homework);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Assign homework to students.
     *
     * @param homework the homework object
     */
    public void assignHomeworkToStudents(Homework homework) {
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query = "SELECT student_id FROM somtoday.classes_and_students WHERE class_id = ?";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setInt(1, homework.getClass_id());
                try (ResultSet rs = statement.executeQuery()) {
                    while (rs.next()) {
                        int student_id = rs.getInt("student_id");
                        String query2 = "INSERT INTO somtoday.students_and_homework (student_id, homework_id, duration) VALUES (?, ?, ?)";
                        try (PreparedStatement statement2 = conn.prepareStatement(query2)) {
                            statement2.setInt(1, student_id);
                            statement2.setInt(2, homework.getId());
                            statement2.setInt(3, homework.getTime_indication());
                            statement2.executeUpdate();
                        }
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Alter the time indication of a homework.
     *
     * @param id              the id of the homework
     * @param time_indication the new time indication
     */
    public void alterHomework(int id, int time_indication) {
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {

            String query = "UPDATE somtoday.homework SET time_indication = ? WHERE id = ?";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setInt(1, time_indication);
                statement.setInt(2, time_indication);
                statement.executeQuery(query);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Get all homework for a student.
     *
     * @param student_id the id of the student
     * @return a list of homework
     */
    public ArrayList<Homework> getHomeworkForStudent(int student_id) {
        ArrayList<Homework> homeworkList = new ArrayList<>();
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query =
                    "SELECT DISTINCT h.*, sh.* FROM somtoday.homework h, somtoday.students_and_homework sh " +
                            "WHERE h.id = sh.homework_id AND sh.student_id = ?";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setInt(1, student_id);
                try (ResultSet rs = statement.executeQuery()) {
                    while (rs.next()) {
                        Homework homework = new Homework();
                        homework.setAddedToCalendar(rs.getBoolean("added_to_calendar"));
                        homework.setStudentHomeworkId(rs.getInt("student_homework_id"));
                        homework.setStatus(rs.getString("status"));
                        homework.setDue_date(rs.getDate("due_date"));
                        homework.setId(rs.getInt("id"));
                        homework.setDescription(rs.getString("description"));
                        homework.setTime_indication(Integer.parseInt(rs.getString("duration")));
                        homework.setIs_cuttable(rs.getBoolean("is_cuttable"));
                        homework.setClass_name(getClassNameForHomework(homework));
                        homeworkList.add(homework);
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return homeworkList;
    }

    /**
     * Get the lesson name for a homework.
     *
     * @param homework the homework object
     * @return the name of the lesson
     */
    public String getClassNameForHomework(Homework homework) {
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query =
                    "SELECT c.name FROM somtoday.class c, somtoday.homework h WHERE h.class_id = c.class_id AND h.id = ?";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setInt(1, homework.getId());
                try (ResultSet rs = statement.executeQuery()) {
                    if (rs.next()) {
                        return rs.getString("name");
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    /**
     * Update the status of a homework.
     *
     * @param studentHomeworkId the id of the student homework
     * @param status            the new status
     */
    public void updateHomeworkStatus(int studentHomeworkId, String status) {
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query = "UPDATE somtoday.students_and_homework sh SET status = ? WHERE " +
                    "sh.student_homework_id = ?";
            ;
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setString(1, status);
                statement.setInt(2, studentHomeworkId);
                statement.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Add a homework to the calendar of a student.
     *
     * @param homework   the homework object
     * @param student_id the id of the student
     */
    public void addToCalendar(Homework homework, int student_id) throws SQLException {
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query =
                    "UPDATE somtoday.students_and_homework SET time = ?, date = ?, added_to_calendar = ? " +
                            "WHERE student_homework_id = ?";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setTime(1, homework.getTime());
                statement.setDate(2, homework.getDate());
                statement.setBoolean(3, true);
                statement.setInt(4, homework.getStudentHomeworkId());
                statement.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void removeFromCalendar(int studentHomeworkId) {
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query = "UPDATE somtoday.students_and_homework SET time = null, date = null, added_to_calendar = false WHERE student_homework_id = ?";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setInt(1, studentHomeworkId);
                statement.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Get the homework that is added to the calendar of a student.
     *
     * @param student_id the id of the student
     * @return a list of homework
     */
    public List<Homework> getHomeworkAddedToCalendar(int student_id) {
        List<Homework> homeworkList = new ArrayList<>();
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query =
                    "SELECT sh.*, h.description, h.time_indication " + "FROM somtoday.students_and_homework sh " +
                            "JOIN somtoday.homework h ON sh.homework_id = h.id " +
                            "WHERE sh.student_id = ? AND sh.added_to_calendar = true;";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setInt(1, student_id);
                try (ResultSet rs = statement.executeQuery()) {
                    while (rs.next()) {
                        Homework homework = new Homework();
                        homework.setStudentHomeworkId(rs.getInt("student_homework_id"));
                        homework.setId(rs.getInt("homework_id"));
                        homework.setDate(rs.getDate("date"));
                        homework.setTime(rs.getTime("time"));
                        homework.setTime_indication(rs.getInt("duration"));
                        homework.setClass_name(getClassNameForHomework(homework));
                        homework.setDescription(rs.getString("description"));
                        homeworkList.add(homework);
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return homeworkList;
    }

    /**
     * Get the homework for a class.
     *
     * @param classId the id of the class
     * @return a list of homework
     */
    public List<Homework> getHomeworkForClass(int classId) {
        List<Homework> homeworkList = new ArrayList<>();
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query =
                    "SELECT * FROM somtoday.homework WHERE class_id = ?";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setInt(1, classId);
                try (ResultSet rs = statement.executeQuery()) {
                    while (rs.next()) {
                        Homework homework = new Homework();
                        homework.setId(rs.getInt("id"));
                        homework.setDescription(rs.getString("description"));
                        homework.setTime_indication(rs.getInt("time_indication"));
                        homework.setIs_cuttable(rs.getBoolean("is_cuttable"));
                        homework.setDue_date(rs.getDate("due_date"));
                        homework.setClass_id(rs.getInt("class_id"));
                        homeworkList.add(homework);
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return homeworkList;
    }

    /**
     * Split a homework into multiple parts.
     *
     * @param homework the homework object
     * @param userId   the id of the user
     */
    public void splitHomework(Homework homework, int userId) {
        System.out.println(homework.getTime_indication() + " divided by " + homework.getPartitions());
        int baseDuration = homework.getTime_indication() / homework.getPartitions();
        int remainingDuration = homework.getTime_indication() % homework.getPartitions();
        // Update the original homework
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query = "UPDATE somtoday.students_and_homework SET duration = ?, added_to_calendar = false," +
                    " time = null, date = null WHERE student_id = ? AND homework_id = ?";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setInt(1, baseDuration + (remainingDuration-- > 0 ? 1 : 0));
                statement.setInt(2, userId);
                statement.setInt(3, homework.getId());
                statement.executeUpdate();
            }
            // Insert the new homework partitions
            String query2 = "INSERT INTO somtoday.students_and_homework (student_id, homework_id, duration) VALUES (?, ?, ?)";
            try (PreparedStatement statement = conn.prepareStatement(query2)) {
                for (int i = 0; i < homework.getPartitions() - 1; i++) {
                    statement.setInt(1, userId);
                    statement.setInt(2, homework.getId());
                    statement.setInt(3, baseDuration + (remainingDuration-- > 0 ? 1 : 0));
                    statement.executeUpdate();
                }
            }
            String query3 = "UPDATE somtoday.homework SET is_cuttable = false WHERE id = ?";
            // Set the original homework to not cuttable
            try (PreparedStatement statement = conn.prepareStatement(query3)) {
                statement.setInt(1, homework.getId());
                statement.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Delete a homework.
     *
     * @param id the id of the homework
     */
    public void deleteHomework(int id) {
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query = "DELETE FROM somtoday.students_and_homework WHERE homework_id = ?";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setInt(1, id);
                statement.executeUpdate();
            }
            String query2 = "DELETE FROM somtoday.homework WHERE id = ?";
            try (PreparedStatement statement = conn.prepareStatement(query2)) {
                statement.setInt(1, id);
                statement.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Generate a random homework id.
     *
     * @return the homework id
     */
    private int generateHomeworkId() {
        UUID uuid = UUID.randomUUID();
        return abs((int) uuid.getLeastSignificantBits());
    }
}
