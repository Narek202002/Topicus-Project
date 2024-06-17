package topicus5.somtoday.util;

import java.sql.*;
public class DatabaseUtil {

    private static String host = "bronto.ewi.utwente.nl";
    private static String dbName = "";
    private static String url = "jdbd:postgresql://" + host + ":5432/" + dbName + "?currentSchema=";

    public static void loadDriver() {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException cnfe) {
            System.out.println("Error loading driver: " + cnfe);
        }
    }
}
