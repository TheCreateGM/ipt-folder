import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Database Manager class
 * Handles all database operations including CRUD operations
 */
public class DatabaseManager {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/donation_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";
    
    /**
     * Get database connection
     */
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found", e);
        }
    }
    
    /**
     * Initialize database and create table if not exists
     */
    public static void initializeDatabase() {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS donations (" +
                "donation_id INT AUTO_INCREMENT PRIMARY KEY, " +
                "donor_name VARCHAR(100) NOT NULL, " +
                "donation_type VARCHAR(50) NOT NULL, " +
                "amount DECIMAL(10,2) NOT NULL, " +
                "donation_date DATE NOT NULL, " +
                "contact_info VARCHAR(100), " +
                "notes TEXT" +
                ")";
        
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(createTableSQL);
            System.out.println("Database initialized successfully");
        } catch (SQLException e) {
            System.err.println("Error initializing database: " + e.getMessage());
        }
    }

    
    /**
     * Create - Add new donation record
     */
    public static boolean addDonation(Donation donation) {
        String sql = "INSERT INTO donations (donor_name, donation_type, amount, donation_date, contact_info, notes) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, donation.getDonorName());
            pstmt.setString(2, donation.getDonationType());
            pstmt.setDouble(3, donation.getAmount());
            pstmt.setDate(4, new java.sql.Date(donation.getDonationDate().getTime()));
            pstmt.setString(5, donation.getContactInfo());
            pstmt.setString(6, donation.getNotes());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error adding donation: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Read - Get all donations
     */
    public static List<Donation> getAllDonations() {
        List<Donation> donations = new ArrayList<>();
        String sql = "SELECT * FROM donations ORDER BY donation_id DESC";
        
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Donation donation = new Donation(
                    rs.getInt("donation_id"),
                    rs.getString("donor_name"),
                    rs.getString("donation_type"),
                    rs.getDouble("amount"),
                    rs.getDate("donation_date"),
                    rs.getString("contact_info"),
                    rs.getString("notes")
                );
                donations.add(donation);
            }
            
        } catch (SQLException e) {
            System.err.println("Error retrieving donations: " + e.getMessage());
        }
        
        return donations;
    }
    
    /**
     * Update - Modify existing donation record
     */
    public static boolean updateDonation(Donation donation) {
        String sql = "UPDATE donations SET donor_name=?, donation_type=?, amount=?, " +
                     "donation_date=?, contact_info=?, notes=? WHERE donation_id=?";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, donation.getDonorName());
            pstmt.setString(2, donation.getDonationType());
            pstmt.setDouble(3, donation.getAmount());
            pstmt.setDate(4, new java.sql.Date(donation.getDonationDate().getTime()));
            pstmt.setString(5, donation.getContactInfo());
            pstmt.setString(6, donation.getNotes());
            pstmt.setInt(7, donation.getDonationId());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating donation: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Delete - Remove donation record
     */
    public static boolean deleteDonation(int donationId) {
        String sql = "DELETE FROM donations WHERE donation_id=?";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, donationId);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deleting donation: " + e.getMessage());
            return false;
        }
    }
}
