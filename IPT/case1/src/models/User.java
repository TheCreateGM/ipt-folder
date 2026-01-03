package models;

import java.sql.Timestamp;

/**
 * User model class represents a user in the system
 * Contains user information and credentials
 */
public class User {
    
    // User attributes
    private int userId;
    private String username;
    private String password;
    private Timestamp createdAt;
    
    /**
     * Default constructor
     */
    public User() {
    }
    
    /**
     * Constructor with username and password
     * Used for registration and login
     */
    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }
    
    /**
     * Full constructor with all fields
     */
    public User(int userId, String username, String password, Timestamp createdAt) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.createdAt = createdAt;
    }
    
    // Getters and Setters
    
    public int getUserId() {
        return userId;
    }
    
    public void setUserId(int userId) {
        this.userId = userId;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public Timestamp getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
    
    /**
     * String representation of User object
     */
    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", username='" + username + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
