package dao;

import static org.mockito.Mockito.*;
import static org.junit.Assert.*;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;

import topicus5.somtoday.dao.HomeworkDAO;
import topicus5.somtoday.model.Homework;

public class HomeworkDAOTest {

    private HomeworkDAO homeworkDAO;
    private Connection connection;
    private PreparedStatement statement;
    private ResultSet resultSet;

    @Before
    public void setUp() throws SQLException {
        homeworkDAO = HomeworkDAO.INSTANCE;
        connection = mock(Connection.class);
        statement = mock(PreparedStatement.class);
        resultSet = mock(ResultSet.class);
        homeworkDAO.setConnection(connection);

        when(connection.prepareStatement(any(String.class))).thenReturn(statement);
        when(statement.executeQuery()).thenReturn(resultSet);
    }

    @Test
    public void testFindHomeworkByID() throws SQLException {
        Homework expectedHomework = new Homework();
        expectedHomework.setId(5);
        expectedHomework.setDue_date(Date.valueOf("2023-06-27"));
        expectedHomework.setDescription("Sample description");
        expectedHomework.setTime_indication(30);
        expectedHomework.setIs_cuttable(true);

        when(resultSet.next()).thenReturn(true);
        when(resultSet.getInt("id")).thenReturn(5);
        when(resultSet.getDate("due_date")).thenReturn(expectedHomework.getDue_date());
        when(resultSet.getString("description")).thenReturn(expectedHomework.getDescription());
        when(resultSet.getString("time_indication")).thenReturn(String.valueOf(expectedHomework.getTime_indication()));
        when(resultSet.getString("is_cuttable")).thenReturn(String.valueOf(expectedHomework.getIs_cuttable()));

        Homework actualHomework = homeworkDAO.findHomeworkByID(5);

        assertEquals(expectedHomework.getId(), actualHomework.getId());
        assertEquals(expectedHomework.getDue_date(), actualHomework.getDue_date());
        assertEquals(expectedHomework.getDescription(), actualHomework.getDescription());
        assertEquals(expectedHomework.getTime_indication(), actualHomework.getTime_indication());
        assertEquals(expectedHomework.getIs_cuttable(), actualHomework.getIs_cuttable());
    }

    @Test
    public void testAddHomework() throws SQLException {
        Homework homework = new Homework();
        homework.setDescription("Sample description");
        homework.setTime_indication(30);
        homework.setIs_cuttable(true);

        when(statement.executeUpdate()).thenReturn(1);

        homeworkDAO.addHomework(homework);

        verify(statement).setString(1, homework.getDescription());
        verify(statement).setInt(2, homework.getTime_indication());
        verify(statement).setBoolean(3, homework.getIs_cuttable());
        verify(statement).executeUpdate();
    }

    @Test
    public void testAlterHomework() throws SQLException {

        homeworkDAO.INSTANCE.alterHomework(5, 45);

        verify(statement).setInt(1, 45);
        verify(statement).setInt(2, 5);
        verify(statement).executeUpdate();
    }

    @Test
    public void testGetHomeworkForStudent() throws SQLException {
        Homework expectedHomework = new Homework();
        expectedHomework.setId(5);
        expectedHomework.setStatus("completed");
        expectedHomework.setDue_date(Date.valueOf("2023-06-27"));
        expectedHomework.setDescription("Sample description");
        expectedHomework.setTime_indication(30);
        expectedHomework.setIs_cuttable(true);

        when(resultSet.next()).thenReturn(true, false);
        when(resultSet.getInt("id")).thenReturn(5);
        when(resultSet.getString("status")).thenReturn("completed");
        when(resultSet.getDate("due_date")).thenReturn(expectedHomework.getDue_date());
        when(resultSet.getString("description")).thenReturn(expectedHomework.getDescription());
        when(resultSet.getString("time_indication")).thenReturn(String.valueOf(expectedHomework.getTime_indication()));
        when(resultSet.getString("is_cuttable")).thenReturn(String.valueOf(expectedHomework.getIs_cuttable()));

        ArrayList<Homework> homeworkList = homeworkDAO.getHomeworkForStudent(1);

        assertEquals(1, homeworkList.size());
        Homework actualHomework = homeworkList.get(0);

        assertEquals(expectedHomework.getId(), actualHomework.getId());
        assertEquals(expectedHomework.getStatus(), actualHomework.getStatus());
        assertEquals(expectedHomework.getDue_date(), actualHomework.getDue_date());
        assertEquals(expectedHomework.getDescription(), actualHomework.getDescription());
        assertEquals(expectedHomework.getTime_indication(), actualHomework.getTime_indication());
        assertEquals(expectedHomework.getIs_cuttable(), actualHomework.getIs_cuttable());
    }

    @Test
    public void testGetClassNameForHomework() throws SQLException {
        Homework homework = new Homework();
        homework.setId(5);

        when(resultSet.next()).thenReturn(true);
        when(resultSet.getString("name")).thenReturn("Mathematics");

        String className = homeworkDAO.getClassNameForHomework(homework);

        assertEquals("Mathematics", className);
    }


    @Test
    public void testUpdateHomeworkStatus() throws SQLException {
        when(statement.executeUpdate()).thenReturn(1);

        homeworkDAO.updateHomeworkStatus(5, 1, "completed");

        verify(statement).setString(1, "completed");
        verify(statement).setInt(2, 5);
        verify(statement).setInt(3, 1);
        verify(statement).executeUpdate();
    }

    @Test
    public void testAddToCalendar() throws SQLException {
        Homework homework = new Homework();
        homework.setId(5);
        homework.setDate(Date.valueOf("2023-06-27"));
        homework.setTime(Time.valueOf("10:00:00"));

        when(statement.executeUpdate()).thenReturn(1);

        homeworkDAO.addToCalendar(homework, 1);

        verify(statement).setTime(1, homework.getTime());
        verify(statement).setDate(2, homework.getDate());
        verify(statement).setBoolean(3, true);
        verify(statement).setInt(4, 1);
        verify(statement).setInt(5, homework.getId());
        verify(statement).executeUpdate();
    }

    @Test
    public void testGetHomeworkAddedToCalendar() throws SQLException {
        Homework expectedHomework = new Homework();
        expectedHomework.setId(5);
        expectedHomework.setDate(Date.valueOf("2023-06-27"));
        expectedHomework.setTime(Time.valueOf("10:00:00"));
        expectedHomework.setTime_indication(30);
        expectedHomework.setDescription("Sample description");

        when(resultSet.next()).thenReturn(true, false);
        when(resultSet.getInt("homework_id")).thenReturn(5);
        when(resultSet.getDate("date")).thenReturn(expectedHomework.getDate());
        when(resultSet.getTime("time")).thenReturn(expectedHomework.getTime());
        when(resultSet.getInt("time_indication")).thenReturn(expectedHomework.getTime_indication());
        when(resultSet.getString("description")).thenReturn(expectedHomework.getDescription());

        List<Homework> homeworkList = homeworkDAO.getHomeworkAddedToCalendar(1);

        assertEquals(1, homeworkList.size());
        Homework actualHomework = homeworkList.get(0);

        assertEquals(expectedHomework.getId(), actualHomework.getId());
        assertEquals(expectedHomework.getDate(), actualHomework.getDate());
        assertEquals(expectedHomework.getTime(), actualHomework.getTime());
        assertEquals(expectedHomework.getTime_indication(), actualHomework.getTime_indication());
        assertEquals(expectedHomework.getDescription(), actualHomework.getDescription());
    }
}

