package topicus5.somtoday.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import topicus5.somtoday.model.Homework;
import topicus5.somtoday.util.DatabaseUtil;
public class HomeworkDAO {


    public Homework findHomeworkByID(int id){

        try(Connection connection = DatabaseUtil.getConnection()) {

            String query = "SELECT * FROM somtoday.homework WHERE id = ?";
            try(PreparedStatement statement = connection.prepareStatement(query)){
                statement.setInt(1, id);
                try(ResultSet rs = statement.executeQuery()){
                    if(rs.next()){
                        Homework homework = new Homework();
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

    public void addHomework(Homework homework){
        try(Connection connection = DatabaseUtil.getConnection()){
            String description = homework.getDescription();
            int time_indication = homework.getTime_indication();
            boolean is_cuttable = homework.getIs_cuttable();

            String query = "INSERT INTO somtoday.homework (lesson, description, time_indication, is_cuttable) VALUES (1, ?, ?, ?)";
            try(PreparedStatement statement = connection.prepareStatement(query)){
                statement.setString(1, description);
                statement.setInt(2, time_indication);
                statement.setBoolean(3, is_cuttable);
                statement.executeQuery(query);
            }

        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    public void alterHomework(int id, int time_indication){
        try(Connection connection = DatabaseUtil.getConnection()){

            String query = "UPDATE sometoday.homework SET time_indication = ? WHERE id = ?";
            try(PreparedStatement statement = connection.prepareStatement(query)){
                statement.setInt(1, time_indication);
                statement.setInt(2, time_indication);
                statement.executeQuery(query);
            }

        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

}
