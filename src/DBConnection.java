import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DBConnection {
    private static final String DB_NAME = "studentdb";
    private static final String SERVER_URL = "jdbc:mysql://localhost:3306/?useSSL=false&serverTimezone=UTC";
    private static final String DB_URL = "jdbc:mysql://localhost:3306/" + DB_NAME + "?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "password";

    /**
     * Get a database connection using JDBC.
     * Update the USER and PASSWORD fields with your own MySQL credentials.
     *
     * @return Connection object or null if connection fails
     */
    public static Connection getConnection() {
        try {
            loadMySqlDriver();
            ensureDatabaseExists();
            return DriverManager.getConnection(DB_URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found. Add the driver jar to the classpath.");
        } catch (SQLException e) {
            System.out.println("Failed to connect to the database: " + e.getMessage());
        }
        return null;
    }

    private static void loadMySqlDriver() throws ClassNotFoundException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException firstException) {
            Class.forName("com.mysql.jdbc.Driver");
        }
    }

    private static void ensureDatabaseExists() throws SQLException {
        try (Connection connection = DriverManager.getConnection(SERVER_URL, USER, PASSWORD);
             PreparedStatement statement = connection.prepareStatement("CREATE DATABASE IF NOT EXISTS " + DB_NAME)) {
            statement.execute();
        }
    }
}
