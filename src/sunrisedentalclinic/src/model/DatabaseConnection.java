package sunrisedentalclinic.src.model;

import java.sql.*;
import javax.swing.JOptionPane;

public class DatabaseConnection {
    private static DatabaseConnection instance;
    private Connection connection;
    private final String URL = "jdbc:mysql://localhost:3306/dental_clinic?useSSL=false&serverTimezone=UTC";
    private final String USERNAME = "root";
    private final String PASSWORD = ""; // Set your MySQL password here
    
    private DatabaseConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("✅ Database connected successfully!");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ MySQL JDBC Driver not found!");
            JOptionPane.showMessageDialog(null, 
                "MySQL JDBC Driver not found!\nPlease add mysql-connector-java.jar to classpath.",
                "Driver Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            System.err.println("❌ Database Connection Error: " + e.getMessage());
            JOptionPane.showMessageDialog(null, 
                "Database Connection Error: " + e.getMessage() + "\n\n" +
                "Please check:\n" +
                "1. MySQL is running\n" +
                "2. Database 'dental_clinic' exists\n" +
                "3. Username and password are correct",
                "Connection Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }
    
    public Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return connection;
    }
    
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // Execute Query - for SELECT statements
    public ResultSet executeQuery(String query, Object... params) {
        PreparedStatement pstmt = null;
        try {
            pstmt = getConnection().prepareStatement(query);
            for (int i = 0; i < params.length; i++) {
                pstmt.setObject(i + 1, params[i]);
            }
            return pstmt.executeQuery();
        } catch (SQLException e) {
            System.err.println("❌ Query Error: " + e.getMessage());
            System.err.println("Query: " + query);
            e.printStackTrace();
            return null;
        }
    }
    
    // Execute Update - for INSERT, UPDATE, DELETE - COMPLETELY FIXED
    public int executeUpdate(String query, Object... params) {
        PreparedStatement pstmt = null;
        try {
            pstmt = getConnection().prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            for (int i = 0; i < params.length; i++) {
                pstmt.setObject(i + 1, params[i]);
            }
            
            System.out.println("🔍 Executing: " + query);
            for (int i = 0; i < params.length; i++) {
                System.out.println("  Param " + (i+1) + ": " + params[i]);
            }
            
            int affectedRows = pstmt.executeUpdate();
            System.out.println("✅ Affected rows: " + affectedRows);
            
            if (affectedRows > 0) {
                ResultSet generatedKeys = pstmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    int generatedId = generatedKeys.getInt(1);
                    System.out.println("✅ Generated ID: " + generatedId);
                    return generatedId;
                }
                return affectedRows;
            }
            return affectedRows;
            
        } catch (SQLException e) {
            System.err.println("❌ Update Error: " + e.getMessage());
            System.err.println("Query: " + query);
            System.err.println("SQL State: " + e.getSQLState());
            System.err.println("Error Code: " + e.getErrorCode());
            e.printStackTrace();
            return -1;
        } finally {
            // Close PreparedStatement to prevent resource leaks
            try {
                if (pstmt != null) {
                    pstmt.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    // Test connection method
    public boolean testConnection() {
        try {
            Statement stmt = getConnection().createStatement();
            ResultSet rs = stmt.executeQuery("SELECT 1");
            boolean result = rs != null && rs.next();
            if (result) {
                System.out.println("✅ Database connection test passed!");
            }
            return result;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}