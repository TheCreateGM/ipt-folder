-- Create database
CREATE DATABASE IF NOT EXISTS donation_db;
USE donation_db;

-- Create donations table
CREATE TABLE IF NOT EXISTS donations (
    id INT AUTO_INCREMENT PRIMARY KEY,
    donor_name VARCHAR(100) NOT NULL,
    donation_amount DECIMAL(10, 2) NOT NULL,
    donation_date DATE NOT NULL,
    contact_number VARCHAR(20),
    email VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insert sample data (optional)
-- INSERT INTO donations (donor_name, donation_amount, donation_date, contact_number, email) 
-- VALUES ('John Doe', 500.00, '2025-10-27', '0123456789', 'john@example.com');
