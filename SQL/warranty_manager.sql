CREATE DATABASE IF NOT EXISTS warranty_manager;

USE warranty_manager;

CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL,
    password VARCHAR(50) NOT NULL
);

INSERT INTO users(username, password)
VALUES ('admin', 'admin123');

CREATE TABLE products (
    product_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    product_name VARCHAR(100) NOT NULL,
    brand VARCHAR(100),
    category VARCHAR(100),
    purchase_date DATE,
    warranty_months INT,
    expiry_date DATE,
    seller VARCHAR(100),
    price DOUBLE,
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);