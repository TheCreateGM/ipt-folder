CREATE DATABASE IF NOT EXISTS triplea;
USE triplea;
CREATE TABLE IF NOT EXISTS orders (
    order_id INT NOT NULL AUTO_INCREMENT,
    customer VARCHAR(200) NOT NULL,
    phone VARCHAR(50),
    address TEXT,
    product VARCHAR(150),
    quantity INT,
    unit_price DOUBLE,
    total DOUBLE,
    payment VARCHAR(50),
    delivery TINYINT(1),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (order_id)
);