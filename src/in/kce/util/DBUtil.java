package in.kce.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {

    private static final String URL = "jdbc:oracle:thin:@172.16.100.14:1521:orcll";
    private static final String USER = "i717824344";
    private static final String PASSWORD = "i717824344";

    public static Connection getConnection() {

        try {
            // Optional (JDBC 4+ doesn't require this, but safe to keep)
            Class.forName("oracle.jdbc.driver.OracleDriver");

            return DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }

        return null;
    }
}