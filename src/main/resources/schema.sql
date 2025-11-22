-- Create Database
CREATE DATABASE IF NOT EXISTS retrokey_db;
USE retrokey_db;

-- Table: words
CREATE TABLE IF NOT EXISTS words (
    id INT AUTO_INCREMENT PRIMARY KEY,
    word VARCHAR(100) NOT NULL,
    difficulty ENUM('EASY', 'MEDIUM', 'HARD') NOT NULL
);

-- Table: players
CREATE TABLE IF NOT EXISTS players (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table: game_results
CREATE TABLE IF NOT EXISTS game_results (
    id INT AUTO_INCREMENT PRIMARY KEY,
    player_id INT,
    score INT NOT NULL,
    accuracy DOUBLE NOT NULL,
    played_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (player_id) REFERENCES players(id) ON DELETE CASCADE
);

-- Insert Initial Data
INSERT INTO words (word, difficulty) VALUES 
('JAVA', 'EASY'),
('CODE', 'EASY'),
('BYTE', 'EASY'),
('LOOP', 'EASY'),
('CLASS', 'MEDIUM'),
('OBJECT', 'MEDIUM'),
('METHOD', 'MEDIUM'),
('THREAD', 'HARD'),
('SERVLET', 'HARD'),
('POLYMORPHISM', 'HARD');
