# RetroKey - Mirror Typing Challenge

![RetroKey Banner](https://via.placeholder.com/1200x300/0a0a0a/00ffff?text=RetroKey+Mirror+Typing+Challenge)

> **Challenge your brain with mirror-reversed text in a stunning neon-soaked environment.**

RetroKey is a unique typing game designed to test your cognitive reflexes by presenting words in **mirror image**. Built with a robust Java Swing desktop client and a modern, retro-styled Web Admin Panel, it offers a complete arcade experience.

---

## Features

### Desktop Game (The Arcade Experience)
Immerse yourself in a distraction-free typing environment.
*   **Mirror Typing Mechanic**: Words appear reversed (e.g., `OLLEH` for `HELLO`). Train your brain to decode and type instantly.
*   **Dynamic Theme System**: Switch between three distinct visual styles:
    *   **Cyberpunk**: High-contrast yellow and blue with glitch aesthetics.
    *   **Vaporwave**: Soft pinks, purples, and nostalgic 80s vibes.
    *   **Matrix**: The classic digital rain green and black.
*   **Real-time Feedback**: Instant visual cues for correct/incorrect keystrokes.
*   **Live Stats**: Track your WPM (Words Per Minute) and Accuracy as you play.
*   **Custom Keybindings**: Remap essential keys like "Restart" or "Quit" to suit your playstyle.

### Web Admin Panel (The Command Center)
Manage the game backend with a beautiful, responsive web interface.
*   **Modern Retro UI**: A completely redesigned interface featuring **Glassmorphism**, **Neon Glow effects**, and a "Holographic HUD" aesthetic.
*   **Word Management**: CRUD (Create, Read, Update, Delete) operations for the game's vocabulary database.
*   **Advanced Analytics**: Visual progress bars and charts to track player performance.
*   **Leaderboards**: View and manage top high scores and accuracy ratings.
*   **Secure Access**: Protected login system for administrators.

---

## Technologies Used

### Backend Core
*   **Java 17**: The foundation of the application.
*   **MySQL 8.2+**: Robust relational database for storing words and scores.
*   **JDBC**: For efficient database connectivity.

### Desktop Client
*   **Java Swing**: Classic GUI toolkit for the game window.
*   **FlatLaf 3.2.5**: Modern Look and Feel library for Swing to achieve the dark, flat aesthetic.

### Web Admin Portal
*   **Java Servlets & JSP**: Server-side rendering for the admin panel.
*   **HTML5 & CSS3**: Custom-built UI with CSS Variables, Flexbox/Grid, and Backdrop Filter effects.
*   **Apache Tomcat 9**: Embedded servlet container (via Cargo plugin) for easy deployment.

### Build & Tools
*   **Apache Maven**: Dependency management and build automation.
*   **JUnit 4**: Unit testing framework.

---

## Screenshots

| Desktop Game - Gameplay | Desktop Game - Menu |
|:---:|:---:|
| ![Gameplay](https://via.placeholder.com/400x300/111/0ff?text=Gameplay+Shot) | ![Menu](https://via.placeholder.com/400x300/111/f0f?text=Menu+Shot) |

| Admin Dashboard | Stats Overview |
|:---:|:---:|
| ![Dashboard](https://via.placeholder.com/400x300/000/0f0?text=Admin+Dashboard) | ![Stats](https://via.placeholder.com/400x300/000/ff0?text=Stats+Page) |

---

## Getting Started

### Prerequisites
Ensure you have the following installed on your system:
*   **Java Development Kit (JDK) 17** or higher
*   **Apache Maven 3.6+**
*   **MySQL Server 8.0+**
*   **Git**

### Installation

1. **Clone the Repository**
    ```bash
    git clone https://github.com/ezManish/Retro_Key.git
    cd RetroKey
    ```

2. **Database Setup**
    Log in to MySQL and run the following script to initialize the database:
    ```sql
    CREATE DATABASE retrokey_db;
    USE retrokey_db;

    CREATE TABLE words (
        id INT AUTO_INCREMENT PRIMARY KEY,
        text VARCHAR(255) NOT NULL,
        difficulty ENUM('EASY', 'MEDIUM', 'HARD') NOT NULL
    );

    CREATE TABLE game_results (
        id INT AUTO_INCREMENT PRIMARY KEY,
        player_id INT NOT NULL,
        score INT NOT NULL,
        accuracy DOUBLE NOT NULL,
        played_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );

    -- Seed initial data
    INSERT INTO words (text, difficulty) VALUES ('JAVA', 'EASY'), ('RETRO', 'EASY'), ('NEON', 'MEDIUM'), ('CYBERPUNK', 'HARD');
    ```

3. **Configure Connection**
    Open `src/main/java/com/retrokey/util/DBConnection.java` and update your credentials:
    ```java
    private static final String URL = "jdbc:mysql://localhost:3306/retrokey_db";
    private static final String USER = "root"; // Your MySQL username
    private static final String PASSWORD = "your_password"; // Your MySQL password
    ```

4. **Build the Project**
    ```bash
    mvn clean package
    ```

---

## How to Run

### Option 1: Desktop Game (Standalone)
Run the game directly using the generated JAR file:
```bash
java -jar target/RetroKey-desktop.jar
```

### Option 2: Native Installer (Windows)
Create a `.exe` installer for easy distribution:
1.  Run the `package_app.bat` script in the root directory.
2.  Find the installer in `target/installer/`.
3.  Run it to install RetroKey on your system.

### Option 3: Web Admin Panel
Start the embedded Tomcat server:
```bash
mvn cargo:run
```
*   **URL**: [http://localhost:9090/RetroKey/](http://localhost:9090/RetroKey/)
*   **Default Login**: `admin` / `admin123`

---

## Project Structure

```
RetroKey/
├── src/main/java/com/retrokey/
│   ├── admin/          # Web Controllers (Servlets)
│   ├── dao/            # Data Access Objects (DB interactions)
│   ├── gui/            # Swing UI Components
│   │   ├── theme/      # Theme implementations (Cyberpunk, Matrix, etc.)
│   │   └── ...         # Panels (Game, Menu, Settings)
│   ├── model/          # POJOs (Word, GameResult)
│   └── util/           # Helpers (DBConnection, Config)
├── src/main/webapp/    # Web Assets
│   ├── css/            # Stylesheets (Retro/Neon styles)
│   ├── WEB-INF/        # Web Configuration
│   └── *.jsp           # Views (Dashboard, Stats, Login)
├── pom.xml             # Maven Build Configuration
└── package_app.bat     # Windows Installer Script
```
---
## Author

Created by **Manish Kumar & Harsh Kumar**

---

**Enjoy the RetroKey typing challenge!**
