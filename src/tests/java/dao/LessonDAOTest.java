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

import topicus5.somtoday.dao.LessonDAO;
import topicus5.somtoday.model.Lesson;
import topicus5.somtoday.util.DatabaseUtil;

public class LessonDAOTest {

    private LessonDAO lessonDAO;
    private Connection connection;
    private PreparedStatement statement;
    private ResultSet resultSet;

    @Before
    public void setUp() throws SQLException {
        lessonDAO = LessonDAO.INSTANCE;
        connection = mock(Connection.class);
        statement = mock(PreparedStatement.class);
        resultSet = mock(ResultSet.class);
        lessonDAO.setConnection(connection);

        when(connection.prepareStatement(any(String.class))).thenReturn(statement);
        when(statement.executeQuery()).thenReturn(resultSet);
    }

    @Test
    public void testGetLessonsForClass() throws SQLException {
        int classId = 1;
        Lesson expectedLesson = new Lesson();
        expectedLesson.setId(1);
        expectedLesson.setClass_id(classId);
        expectedLesson.setDate(Date.valueOf("2022-01-01"));
        expectedLesson.setStart_time(Time.valueOf("10:00:00"));
        expectedLesson.setDuration(60);

        when(resultSet.next()).thenReturn(true).thenReturn(false);
        when(resultSet.getInt("id")).thenReturn(expectedLesson.getId());
        when(resultSet.getInt("class_id")).thenReturn(expectedLesson.getClass_id());
        when(resultSet.getDate("date")).thenReturn(expectedLesson.getDate());
        when(resultSet.getTime("start_time")).thenReturn(expectedLesson.getStart_time());
        when(resultSet.getInt("duration")).thenReturn(expectedLesson.getDuration());

        List<Lesson> actualLessons = lessonDAO.getLessonsForClass(classId);

        assertEquals(1, actualLessons.size());
        Lesson actualLesson = actualLessons.get(0);
        assertEquals(expectedLesson.getId(), actualLesson.getId());
        assertEquals(expectedLesson.getClass_id(), actualLesson.getClass_id());
        assertEquals(expectedLesson.getDate(), actualLesson.getDate());
        assertEquals(expectedLesson.getStart_time(), actualLesson.getStart_time());
        assertEquals(expectedLesson.getDuration(), actualLesson.getDuration());
    }

    @Test
    public void testAddLesson() throws SQLException {
        Lesson lesson = new Lesson();
        lesson.setClass_id(1);
        lesson.setDate(Date.valueOf("2022-01-01"));
        lesson.setStart_time(Time.valueOf("10:00:00"));
        lesson.setDuration(60);

        when(statement.executeUpdate()).thenReturn(1);

        lessonDAO.addLesson(lesson);

        verify(statement).setInt(1, lesson.getClass_id());
        verify(statement).setDate(2, lesson.getDate());
        verify(statement).setTime(3, lesson.getStart_time());
        verify(statement).setInt(4, lesson.getDuration());
        verify(statement).executeUpdate();
    }

    @Test
    public void testDeleteLesson() throws SQLException {
        int lessonId = 1;
        when(statement.executeUpdate()).thenReturn(1);

        lessonDAO.deleteLesson(lessonId);

        verify(statement).setInt(1, lessonId);
        verify(statement).executeUpdate();
    }

    @Test
    public void testGetLessonsForStudent() throws SQLException {
        int studentId = 1;
        Lesson expectedLesson = new Lesson();
        expectedLesson.setId(1);
        expectedLesson.setClass_id(1);
        expectedLesson.setClassName("Math");
        expectedLesson.setDate(Date.valueOf("2022-01-01"));
        expectedLesson.setStart_time(Time.valueOf("10:00:00"));
        expectedLesson.setDuration(60);

        when(resultSet.next()).thenReturn(true).thenReturn(false);
        when(resultSet.getInt("id")).thenReturn(expectedLesson.getId());
        when(resultSet.getString("class_name")).thenReturn(expectedLesson.getClassName());
        when(resultSet.getInt("class_id")).thenReturn(expectedLesson.getClass_id());
        when(resultSet.getDate("date")).thenReturn(expectedLesson.getDate());
        when(resultSet.getTime("start_time")).thenReturn(expectedLesson.getStart_time());
        when(resultSet.getInt("duration")).thenReturn(expectedLesson.getDuration());

        List<Lesson> actualLessons = lessonDAO.getLessonsForStudent(studentId);

        assertEquals(1, actualLessons.size());
        Lesson actualLesson = actualLessons.get(0);
        assertEquals(expectedLesson.getId(), actualLesson.getId());
        assertEquals(expectedLesson.getClassName(), actualLesson.getClassName());
        assertEquals(expectedLesson.getClass_id(), actualLesson.getClass_id());
        assertEquals(expectedLesson.getDate(), actualLesson.getDate());
        assertEquals(expectedLesson.getStart_time(), actualLesson.getStart_time());
        assertEquals(expectedLesson.getDuration(), actualLesson.getDuration());
    }
}
