package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Database connection handler with Singleton pattern
public class DatabaseConnection {
    
    // Connection parameters
    private static final String URL = "jdbc:mysql://localhost:3306/notes_db";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // XAMPP default
    
    // Connection instance
    private static Connection connection = null;
    
    // Prevent instantiation
    private DatabaseConnection() {
    }
    
    // Get database connection
    public static Connection getConnection() {
        try {
            // Try compatible drivers
            String[] driverClasses = {
                "com.mysql.cj.jdbc.Driver",  // MySQL 8.x
                "com.mysql.jdbc.Driver"      // MySQL 5.x
            };
            
            boolean driverLoaded = false;
            for (String driverClass : driverClasses) {
                try {
                    Class.forName(driverClass);
                    driverLoaded = true;
                    System.out.println("Loaded driver: " + driverClass);
                    break;
                } catch (ClassNotFoundException e) {
                    // Try next driver
                }
            }
            
            if (!driverLoaded) {
                throw new ClassNotFoundException("No compatible MySQL driver found");
            }
            
            // Create connection if needed
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Database connected successfully!");
            }
            
            return connection;
            
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found!");
            System.err.println("Error: " + e.getMessage());
            System.err.println("Please add a compatible mysql-connector-java JAR to your project.");
            return null;
            
        } catch (UnsupportedClassVersionError e) {
            System.err.println("MySQL JDBC Driver version incompatible with current Java version!");
            System.err.println("Error: " + e.getMessage());
            System.err.println("Please use a MySQL Connector JAR compatible with Java 6.");
            return null;
            
        } catch (SQLException e) {
            System.err.println("Database connection failed!");
            System.err.println("Please check:");
            System.err.println("1. XAMPP MySQL service is running");
            System.err.println("2. Database 'notes_db' exists");
            System.err.println("3. Connection credentials are correct");
            e.printStackTrace();
            return null;
        } catch (Exception e) {
            System.err.println("Unexpected error during database connection!");
            e.printStackTrace();
            return null;
        }
    }
    
    // Close database connection
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("Error closing database connection!");
            e.printStackTrace();
        }
    }
    
    // Test database connection
    public static boolean testConnection() {
        Connection conn = getConnection();
        return conn != null;
    }
}
