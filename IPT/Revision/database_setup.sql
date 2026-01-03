-- Create Database
CREATE DATABASE IF NOT EXISTS triple_a_bundle;

USE triple_a_bundle;

-- Create Orders Table
CREATE TABLE IF NOT EXISTS orders (
    id INT AUTO_INCREMENT PRIMARY KEY,
    order_id VARCHAR(50) UNIQUE NOT NULL,
    customer_name VARCHAR(100) NOT NULL,
    phone_number VARCHAR(20) NOT NULL,
    email VARCHAR(100),
    product_type VARCHAR(100) NOT NULL,
    quantity INT NOT NULL,
    delivery_method VARCHAR(20) NOT NULL,
    gift_wrap BOOLEAN DEFAULT FALSE,
    address TEXT NOT NULL,
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_order_id (order_id),
    INDEX idx_customer_name (customer_name),
    INDEX idx_phone_number (phone_number)
);

-- Insert Sample Data
INSERT INTO orders (order_id, customer_name, phone_number, email, product_type, quantity, delivery_method, gift_wrap, address) VALUES
('ORD1001', 'Ahmad bin Ali', '012-3456789', 'ahmad@email.com', 'Bundle A - RM50', 2, 'Delivery', TRUE, 'No. 123, Jalan Merdeka, 50000 Kuala Lumpur'),
('ORD1002', 'Siti Nurhaliza', '013-9876543', 'siti@email.com', 'Bundle B - RM75', 1, 'Pickup', FALSE, 'No. 456, Jalan Raja, 47000 Petaling Jaya'),
('ORD1003', 'Lee Wei Ming', '014-5551234', 'lee@email.com', 'Bundle C - RM100', 3, 'Delivery', TRUE, 'No. 789, Jalan Bukit, 10000 Penang'),
('ORD1004', 'Raj Kumar', '016-7778888', 'raj@email.com', 'Bundle D - RM150', 1, 'Delivery', FALSE, 'No. 321, Jalan Sentosa, 80000 Johor Bahru'),
('ORD1005', 'Fatimah Abdullah', '017-2223333', 'fatimah@email.com', 'Custom Bundle', 2, 'Pickup', TRUE, 'No. 654, Jalan Ampang, 50450 Kuala Lumpur');
