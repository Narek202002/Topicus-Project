package dao;

import topicus5.somtoday.dao.ClassDAO;
import topicus5.somtoday.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.sql.*;
import java.util.List;
import topicus5.somtoday.model.Class;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ClassDAOTest {

    @Mock
    private Connection connection;
    @Mock
    private PreparedStatement statement;
    @Mock
    private ResultSet resultSet;

    private ClassDAO classDAO;

    @BeforeEach
    public void setup() throws SQLException {
        MockitoAnnotations.openMocks(this);
        when(connection.prepareStatement(anyString())).thenReturn(statement);
        when(statement.executeQuery()).thenReturn(resultSet);
        classDAO = ClassDAO.INSTANCE;
        classDAO.setConnection(connection);
    }

    @Test
    public void getClassesForTeacherReturnsCorrectClasses() throws SQLException {
        when(resultSet.next()).thenReturn(true).thenReturn(false);
        when(resultSet.getInt("class_id")).thenReturn(1);
        when(resultSet.getString("name")).thenReturn("Class1");
        when(resultSet.getInt("teacher_id")).thenReturn(1);

        List<Class> classes = classDAO.getClassesForTeacher(1);

        assertEquals(1, classes.size());
        assertEquals("Class1", classes.get(0).getName());
    }

    @Test
    public void getClassesForTeacherReturnsEmptyListWhenNoClasses() throws SQLException {
        when(resultSet.next()).thenReturn(false);

        List<Class> classes = classDAO.getClassesForTeacher(1);

        assertTrue(classes.isEmpty());
    }

    @Test
    public void getStudentsForClassReturnsCorrectStudents() throws SQLException {
        when(resultSet.next()).thenReturn(true).thenReturn(false);
        when(resultSet.getInt("id")).thenReturn(1);
        when(resultSet.getString("first_name")).thenReturn("John");
        when(resultSet.getString("last_name")).thenReturn("Doe");
        when(resultSet.getString("email")).thenReturn("john.doe@example.com");

        List<User> users = classDAO.getStudentsForClass(1);

        assertEquals(1, users.size());
        assertEquals("John", users.get(0).getFirstName());
        assertEquals("Doe", users.get(0).getLastName());
    }
}