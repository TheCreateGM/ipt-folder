-- ============================================
-- Note Application Database Setup
-- ============================================

-- Create database if not exists
CREATE DATABASE IF NOT EXISTS notes_db;

-- Use the database
USE notes_db;

-- ============================================
-- Table: users
-- Purpose: Store user account information
-- ============================================
CREATE TABLE IF NOT EXISTS users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- Table: notes
-- Purpose: Store user notes
-- ============================================
CREATE TABLE IF NOT EXISTS notes (
    note_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    title VARCHAR(100) NOT NULL,
    content TEXT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    INDEX idx_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- Sample Data (Optional - for testing)
-- ============================================
-- Insert a test user (username: admin, password: admin123)
INSERT INTO users (username, password) VALUES ('admin', 'admin123');

-- Insert sample notes for the test user
INSERT INTO notes (user_id, title, content) VALUES 
(1, 'Welcome Note', 'Welcome to the Note Application! This is your first note.'),
(1, 'Shopping List', 'Milk, Eggs, Bread, Butter, Coffee'),
(1, 'Meeting Notes', 'Discuss project timeline and deliverables for Q1 2026');

-- ============================================
-- Verify Tables Created
-- ============================================
SHOW TABLES;

-- Display table structures
DESCRIBE users;
DESCRIBE notes;
