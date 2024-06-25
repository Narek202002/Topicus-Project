package topicus5.somtoday.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import topicus5.somtoday.model.Lesson;
import topicus5.somtoday.util.DatabaseUtil;

public enum LessonDAO {
    INSTANCE;
    /**
     * Get all lessons for a class.
     *
     * @param class_id the class id
     * @return a list of lessons
     */
    public List<Lesson> getLessonsForClass(int class_id) {
        List<Lesson> lessons = new ArrayList<>();
        try(Connection connection = DatabaseUtil.getConnection()) {
            String query = "SELECT * FROM somtoday.lesson WHERE class_id = ?;";
            try(PreparedStatement statement = connection.prepareStatement(query)) {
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
}
