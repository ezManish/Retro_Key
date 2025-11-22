# RetroKey - Mirror Typing Challenge

A retro-themed typing game with **mirror-reversed text** to challenge your typing skills! Features a stunning neon-styled desktop GUI application and a web-based admin panel for managing game content.

## Features

### Desktop Game (Swing GUI)
- **Retro Neon Theme**: Dark background with vibrant cyan and pink neon colors
- **Mirror Typing Challenge**: Type words shown in reverse/mirror text
- **Multiple Difficulty Levels**: Easy, Medium, and Hard word sets
- **Real-time Scoring**: Track your accuracy and speed

### Web Admin Panel
- **Word Management**: Add, view, and delete words for the game
- **Difficulty Classification**: Organize words by difficulty level
- **Game Statistics**: View top 10 high scores with player performance metrics
- **Visual Progress Bars**: Accuracy tracking with colorful indicators

## Technologies Used

**Backend:**
- Java 17
- MySQL Database
- Java Servlets & JSP

**Desktop UI:**
- Java Swing

**Web UI:**
- HTML/CSS

**Server:**
- Apache Tomcat 9.x (Embedded via Cargo)

## Prerequisites

Before you begin, ensure you have the following installed:
- **Java Development Kit (JDK) 17** or higher
- **Apache Maven 3.6+**
- **MySQL 8.0+**
- Git (for cloning the repository)

## Installation & Setup

### 1. Clone the Repository
```bash
git clone https://github.com/ezManish/Retro_Key.git
cd RetroKey
```

### 2. Database Setup

Create the MySQL database and tables:

```sql
-- Create database
CREATE DATABASE retrokey_db;
USE retrokey_db;

-- Create words table
CREATE TABLE words (
    id INT AUTO_INCREMENT PRIMARY KEY,
    text VARCHAR(255) NOT NULL,
    difficulty ENUM('EASY', 'MEDIUM', 'HARD') NOT NULL
);

-- Create game_results table
CREATE TABLE game_results (
    id INT AUTO_INCREMENT PRIMARY KEY,
    player_id INT NOT NULL,
    score INT NOT NULL,
    accuracy DOUBLE NOT NULL,
    played_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insert sample words
INSERT INTO words (text, difficulty) VALUES
('HELLO', 'EASY'),
('WORLD', 'EASY'),
('JAVA', 'EASY'),
('PROGRAMMING', 'MEDIUM'),
('ALGORITHM', 'MEDIUM'),
('POLYMORPHISM', 'HARD'),
('ENCAPSULATION', 'HARD');
```

### 3. Configure Database Connection

Edit the database credentials in `src/main/java/com/retrokey/util/DBConnection.java`:

```java
private static final String URL = "jdbc:mysql://localhost:3306/retrokey_db";
private static final String USER = "root";
private static final String PASSWORD = "your_password_here";
```

### 4. Build the Project

```bash
mvn clean package
```

## Running the Application

### Option 1: Run Desktop Game Only

```bash
java -cp "target/RetroKey/WEB-INF/classes;target/RetroKey/WEB-INF/lib/*" com.retrokey.gui.MainFrame
```

**Note:** On Unix/Linux/Mac, use `:` instead of `;`:
```bash
java -cp "target/RetroKey/WEB-INF/classes:target/RetroKey/WEB-INF/lib/*" com.retrokey.gui.MainFrame
```

### Option 2: Run Web Admin Panel

```bash
mvn package cargo:run
```

The admin panel will be available at: **http://localhost:9090/RetroKey/**

Default Admin Credentials:
- **Username:** `admin`
- **Password:** `admin123`

### Option 3: Run Both Simultaneously

1. Start the web server in one terminal:
   ```bash
   mvn package cargo:run
   ```

2. Start the desktop game in another terminal:
   ```bash
   java -cp "target/RetroKey/WEB-INF/classes;target/RetroKey/WEB-INF/lib/*" com.retrokey.gui.MainFrame
   ```

## Project Structure

```
RetroKey/
├── src/
│   └── main/
│       ├── java/com/retrokey/
│       │   ├── admin/          # Admin servlets (login, word management, stats)
│       │   ├── dao/            # Database access objects
│       │   ├── gui/            # Swing desktop application
│       │   ├── model/          # Data models (Word, GameResult, etc.)
│       │   ├── service/        # Business logic layer
│       │   └── util/           # Utilities (DB connection, etc.)
│       └── webapp/
│           ├── dashboard.jsp   # Admin dashboard
│           ├── stats.jsp       # Game statistics page
│           ├── index.jsp       # Login page
│           └── WEB-INF/
│               └── web.xml     # Servlet configuration
├── pom.xml                     # Maven configuration
└── README.md                   # This file
```

## How to Play

1. **Launch the desktop game**
2. **Select difficulty level** from the main menu
3. **Type the mirrored words** correctly and quickly
4. **Track your score** based on accuracy and speed
5. **View your results** when the game ends
6. **Check the leaderboard** on the web admin panel!

## Configuration

### Change Web Server Port
Edit `pom.xml` and modify the Cargo plugin configuration:
```xml
<cargo.servlet.port>9090</cargo.servlet.port>
```

### Customize Game Words
Use the web admin panel to add/remove words and set difficulty levels.

## Troubleshooting

**Database Connection Issues:**
- Verify MySQL is running: `mysql -u root -p`
- Check credentials in `DBConnection.java`
- Ensure database `retrokey_db` exists

**Build Failures:**
- Verify Java 17 is installed: `java -version`
- Clear Maven cache: `mvn clean`
- Update dependencies: `mvn dependency:resolve`


## Author

Created by [Manish Kumar & Harsh Kumar]

---

**Enjoy the RetroKey typing challenge!**
