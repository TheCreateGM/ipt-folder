-- Database Setup Script for Donation Management System
-- This script creates the database and table structure

-- Create database
CREATE DATABASE IF NOT EXISTS donation_db;

-- Use the database
USE donation_db;

-- Create donations table
CREATE TABLE IF NOT EXISTS donations (
    donation_id INT AUTO_INCREMENT PRIMARY KEY,
    donor_name VARCHAR(100) NOT NULL,
    donation_type VARCHAR(50) NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    donation_date DATE NOT NULL,
    contact_info VARCHAR(100),
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Insert sample data (optional)
INSERT INTO donations (donor_name, donation_type, amount, donation_date, contact_info, notes) VALUES
('Ahmad bin Ali', 'Money', 500.00, '2025-01-15', 'ahmad@email.com', 'Monthly donation'),
('Siti Nurhaliza', 'Food', 200.00, '2025-01-20', '012-3456789', 'Food supplies for orphanage'),
('John Doe', 'Clothing', 150.00, '2025-02-01', 'john@email.com', 'Winter clothes donation'),
('Mary Jane', 'Volunteer Hours', 40.00, '2025-02-05', '019-8765432', '40 hours of volunteer work'),
('Ali Hassan', 'Money', 1000.00, '2025-02-10', 'ali@email.com', 'Zakat contribution');

-- Display all donations
SELECT * FROM donations;
