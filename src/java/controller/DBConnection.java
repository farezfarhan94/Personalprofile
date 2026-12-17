package controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * JDBC helper for Oracle Express Edition (XE).
 * DB user: student_profiles / student_profiles  (see sql/setup_oracle.sql)
 */
public class DBConnection {

    private static final String URL = "jdbc:oracle:thin:@localhost:1521:XE";
    private static final String USER = "student_profiles";
    private static final String PASSWORD = "student_profiles";

    static {
        try {
            Class.forName("oracle.jdbc.OracleDriver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(
                "Oracle JDBC driver not found. Add ojdbc6.jar to WEB-INF/lib.", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
