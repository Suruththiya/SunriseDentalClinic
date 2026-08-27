package sunrisedentalclinic.src.model;



import java.sql.*;

public class UserModel {
    private DatabaseConnection db;
    
    public static class User {
        private int userId;
        private String username;
        private String password;
        private String fullName;
        private String role;
        private boolean isActive;
        
        public int getUserId() { return userId; }
        public void setUserId(int userId) { this.userId = userId; }
        
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
        
        public String getFullName() { return fullName; }
        public void setFullName(String fullName) { this.fullName = fullName; }
        
        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }
        
        public boolean isActive() { return isActive; }
        public void setActive(boolean active) { isActive = active; }
    }
    
    public UserModel() {
        db = DatabaseConnection.getInstance();
    }
    
    // Authenticate user
    public User authenticate(String username, String password) {
        String query = "SELECT * FROM users WHERE username = ? AND password = ? AND is_active = TRUE";
        
        try {
            ResultSet rs = db.executeQuery(query, username, password);
            if (rs != null && rs.next()) {
                User user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setUsername(rs.getString("username"));
                user.setFullName(rs.getString("full_name"));
                user.setRole(rs.getString("role"));
                user.setActive(rs.getBoolean("is_active"));
                
                // Update last login
                updateLastLogin(user.getUserId());
                
                return user;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    // Update last login time
    private void updateLastLogin(int userId) {
        String query = "UPDATE users SET last_login = NOW() WHERE user_id = ?";
        db.executeUpdate(query, userId);
    }
    
    // Get user by ID
    public User getUserById(int userId) {
        String query = "SELECT * FROM users WHERE user_id = ?";
        try {
            ResultSet rs = db.executeQuery(query, userId);
            if (rs != null && rs.next()) {
                User user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setUsername(rs.getString("username"));
                user.setFullName(rs.getString("full_name"));
                user.setRole(rs.getString("role"));
                user.setActive(rs.getBoolean("is_active"));
                return user;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}