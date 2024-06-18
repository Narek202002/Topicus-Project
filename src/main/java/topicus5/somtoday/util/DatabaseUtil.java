package topicus5.somtoday.util;

import java.sql.*;
public class DatabaseUtil {

    private static final String host = "bronto.ewi.utwente.nl";
    private static final String dbName = "";
    private static final String url = "jdbc:postgresql://" + host + ":5432/" + dbName + "?currentSchema=Topicus5";
    private static final String username = "dab_di23242b_222";
    private final static String password = "r4LDvG5GB0c17pNE";
    private static Connection con;

    public static Connection getConnection() {
        try {
            Class.forName("org.postgresql.Driver");
            try {
                con = DriverManager.getConnection(url, username, password);
            }
            catch (SQLException sqle) {
                System.out.println("Failed to get connection: " + sqle);
            }
        } catch (ClassNotFoundException cnfe) {
            System.out.println("Error loading driver: " + cnfe);
        }
        return con;
    }

    public static void main(String[] args) throws SQLException {
        Connection connection = getConnection();
        String query = "SELECT * FROM somtoday.person";
        ResultSet resultset = connection.createStatement().executeQuery(query);
        while (resultset.next()) {
            int i = 1;
            System.out.println(resultset.getString("first_name"));
        }
    }
}
