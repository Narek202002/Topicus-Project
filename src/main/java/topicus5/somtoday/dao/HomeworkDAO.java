package topicus5.somtoday.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import topicus5.somtoday.model.Homework;
import topicus5.somtoday.util.DatabaseUtil;

public enum HomeworkDAO {
    INSTANCE;

    /**
     * Find a homework by id.
     *
     * @param id the id
     * @return the homework
     */

    Connection connection;

    public void setConnection(Connection connection) {
        this.connection = connection;
    }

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
                        homework.setIs_cuttable(Boolean.parseBoolean(rs.getString("is_cuttable")));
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
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String description = homework.getDescription();
            int time_indication = homework.getTime_indication();
            boolean is_cuttable = homework.getIs_cuttable();

            String query =
                    "INSERT INTO somtoday.homework ( description, time_indication, is_cuttable) VALUES (1, ?, ?, ?)";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setString(1, description);
                statement.setInt(2, time_indication);
                statement.setBoolean(3, is_cuttable);
                statement.executeUpdate();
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
                statement.setInt(2, id);
                statement.executeUpdate();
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
                        homework.setStatus(rs.getString("status"));
                        homework.setDue_date(rs.getDate("due_date"));
                        homework.setId(rs.getInt("id"));
                        homework.setDescription(rs.getString("description"));
                        homework.setTime_indication(
                                Integer.parseInt(rs.getString("time_indication")));
                        homework.setIs_cuttable(Boolean.parseBoolean(rs.getString("is_cuttable")));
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
     * @param homework_id the id of the homework
     * @param student_id  the id of the student
     * @param status      the new status
     */
    public void updateHomeworkStatus(int homework_id, int student_id, String status) {
        try (Connection conn = this.connection != null ? this.connection : DatabaseUtil.getConnection()) {
            String query = "UPDATE somtoday.students_and_homework sh SET status = ? WHERE " +
                    "sh.homework_id = ? AND sh.student_id = ?";
            ;
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setString(1, status);
                statement.setInt(2, homework_id);
                statement.setInt(3, student_id);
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
                            "WHERE student_id = ? AND homework_id = ?";
            try (PreparedStatement statement = conn.prepareStatement(query)) {
                statement.setTime(1, homework.getTime());
                statement.setDate(2, homework.getDate());
                statement.setBoolean(3, true);
                statement.setInt(4, student_id);
                statement.setInt(5, homework.getId());
                statement.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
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
                        homework.setId(rs.getInt("homework_id"));
                        homework.setDate(rs.getDate("date"));
                        homework.setTime(rs.getTime("time"));
                        homework.setTime_indication(rs.getInt("time_indication"));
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
}
