package dao;

import static org.mockito.Mockito.*;
import static org.junit.Assert.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;

import topicus5.somtoday.dao.UserDAO;
import topicus5.somtoday.model.User;
import topicus5.somtoday.util.DatabaseUtil;

public class UserDAOTest {

    private UserDAO userDAO;
    private Connection connection;
    private PreparedStatement statement;
    private ResultSet resultSet;

    @Before
    public void setUp() throws SQLException {
        userDAO = UserDAO.INSTANCE;
        connection = mock(Connection.class);
        statement = mock(PreparedStatement.class);
        resultSet = mock(ResultSet.class);
        userDAO.setConnection(connection);

        when(connection.prepareStatement(any(String.class))).thenReturn(statement);
        when(statement.executeQuery()).thenReturn(resultSet);
    }

    @Test
    public void testFindUserByEmail() throws SQLException {
        String email = "test@example.com";
        String role = "student";
        User expectedUser = new User();
        expectedUser.setEmail(email);
        expectedUser.setPassword("password123");

        when(resultSet.next()).thenReturn(true);
        when(resultSet.getString("email")).thenReturn(email);
        when(resultSet.getString("password")).thenReturn("password123");

        User actualUser = userDAO.findUserByEmail(email, role);

        assertEquals(expectedUser.getEmail(), actualUser.getEmail());
        assertEquals(expectedUser.getPassword(), actualUser.getPassword());
    }

    @Test
    public void testGetId() throws SQLException {
        String email = "test@example.com";
        int expectedId = 1;

        when(resultSet.next()).thenReturn(true);
        when(resultSet.getInt("id")).thenReturn(expectedId);

        int actualId = userDAO.getId(email);

        assertEquals(expectedId, actualId);
    }

    @Test
    public void testInsertUser() throws SQLException {
        String firstName = "John";
        String lastName = "Doe";
        String email = "john.doe@example.com";
        String password = "password123";
        String role = "student";

        when(statement.executeUpdate()).thenReturn(1);
        when(resultSet.next()).thenReturn(true);
        when(resultSet.getInt("id")).thenReturn(1);

        userDAO.insertUser(firstName, lastName, email, password, role);

        // Verify first insert into person table
        verify(statement, times(1)).setString(1, firstName);
        verify(statement, times(1)).setString(2, lastName);
        verify(statement, times(1)).setString(3, email);
        verify(statement, times(1)).setString(4, password);
        verify(statement, times(2)).executeUpdate();

        // Verify second insert into role table
        verify(statement, times(1)).setInt(1, 1);
        verify(statement, times(2)).executeUpdate();
    }

    @Test
    public void testGetUserFromName() throws SQLException {
        String firstName = "John";
        String lastName = "Doe";
        User expectedUser = new User();
        expectedUser.setId(1);
        expectedUser.setFirstName(firstName);
        expectedUser.setLastName(lastName);
        expectedUser.setEmail("john.doe@example.com");

        when(resultSet.next()).thenReturn(true);
        when(resultSet.getInt("id")).thenReturn(1);
        when(resultSet.getString("first_name")).thenReturn(firstName);
        when(resultSet.getString("last_name")).thenReturn(lastName);
        when(resultSet.getString("email")).thenReturn("john.doe@example.com");

        User actualUser = userDAO.getUserFromName(firstName, lastName);

        assertEquals(expectedUser.getId(), actualUser.getId());
        assertEquals(expectedUser.getFirstName(), actualUser.getFirstName());
        assertEquals(expectedUser.getLastName(), actualUser.getLastName());
        assertEquals(expectedUser.getEmail(), actualUser.getEmail());
    }
}
