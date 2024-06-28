package topicus5.somtoday.util;

import java.sql.*;
/**
 * Database utility.
 */
public class DatabaseUtil {

    private static final String host = "bronto.ewi.utwente.nl";
    private static final String dbName = "";
    private static final String url = "jdbc:postgresql://" + host + ":5432/" + dbName + "?currentSchema=Topicus5";
    private static final String username = "dab_di23242b_222";
    private final static String password = "r4LDvG5GB0c17pNE";
    private static Connection con;

    /**
     * Get a connection to the database.
     * @return The connection to the database.
     */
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
}
