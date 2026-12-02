-- triage_db.sql
-- Run this once in MySQL before starting the Java program.

CREATE DATABASE IF NOT EXISTS triage_db;
USE triage_db;

CREATE TABLE IF NOT EXISTS patients (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    age INT,
    symptoms VARCHAR(100),
    severity INT,                              -- 1 = most critical, 5 = least urgent
    arrival_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(20) DEFAULT 'WAITING'       -- WAITING or TREATED
);

-- optional sample data for testing (remove if you want to start empty)
INSERT INTO patients (name, age, symptoms, severity) VALUES
('Ravi', 45, 'Chest pain', 2),
('Meena', 8, 'High fever', 3),
('Arun', 30, 'Minor cut on hand', 5),
('Priya', 60, 'Unconscious', 1);
