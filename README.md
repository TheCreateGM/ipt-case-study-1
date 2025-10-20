# Note Application - Java AWT/Swing with MySQL

## Project Overview
A simple Note Application built with Java AWT/Swing for the frontend and MySQL for the backend database. This application allows users to register, login, and manage their personal notes.

## ✨ Key Features
- **User Registration and Authentication** - Secure account creation and login
- **Create, Read, Update, and Delete Notes** - Full CRUD operations
- **Secure Data Storage** - MySQL database with prepared statements
- **User-specific Note Management** - Each user sees only their notes
- **Simple and Intuitive GUI** - Professional Java Swing interface

## Prerequisites
1. **Java Development Kit (JDK)** - Version 8 or higher
   - Download from: https://www.oracle.com/java/technologies/downloads/
   - Verify installation: `java -version`

2. **XAMPP** - For MySQL Database
   - Download from: https://www.apachefriends.org/
   - Install and start Apache and MySQL services

3. **MySQL Connector/J** - JDBC Driver
   - Download from: https://dev.mysql.com/downloads/connector/j/
   - Or use the included `mysql-connector-java-8.0.33.jar`

4. **IDE (Optional but Recommended)**
   - IntelliJ IDEA Community Edition
   - Eclipse IDE
   - NetBeans

## Installation Guide

### Step 1: Install XAMPP
1. Download XAMPP for your operating system
2. Run the installer and follow the installation wizard
3. Install to default location (C:\xampp on Windows)
4. Launch XAMPP Control Panel
5. Start **Apache** and **MySQL** services

### Step 2: Setup MySQL Database
1. Open your web browser
2. Navigate to: `http://localhost/phpmyadmin`
3. Click on "New" to create a new database
4. Name it: `notes_db`
5. Click "Create"
6. Select the `notes_db` database
7. Click on "SQL" tab
8. Copy and paste the SQL script from `database/setup.sql`
9. Click "Go" to execute

### Step 3: Setup Java Project
1. Extract the project files to your desired location
2. Open your IDE (IntelliJ IDEA, Eclipse, or NetBeans)
3. Import the project as a Java project
4. Add MySQL Connector/J to your project:
   - **IntelliJ IDEA**: File → Project Structure → Libraries → + → Java → Select `mysql-connector-java-8.0.33.jar`
   - **Eclipse**: Right-click project → Build Path → Add External Archives → Select the JAR file
   - **NetBeans**: Right-click Libraries → Add JAR/Folder → Select the JAR file

### Step 4: Configure Database Connection
1. Open `src/database/DatabaseConnection.java`
2. Verify the connection settings:
   ```java
   String url = "jdbc:mysql://localhost:3306/notes_db";
   String user = "root";
   String password = ""; // Default XAMPP password is empty
   ```
3. If you changed MySQL password, update it here

## Project Structure
```
NoteApplication/
├── src/
│   ├── database/
│   │   └── DatabaseConnection.java    # Database connection handler
│   ├── models/
│   │   ├── User.java                  # User model
│   │   └── Note.java                  # Note model
│   ├── dao/
│   │   ├── UserDAO.java               # User data access operations
│   │   └── NoteDAO.java               # Note data access operations
│   ├── gui/
│   │   ├── LoginFrame.java            # Login window
│   │   ├── RegisterFrame.java         # Registration window
│   │   └── MainFrame.java             # Main application window
│   └── Main.java                      # Application entry point
├── database/
│   └── setup.sql                      # Database schema
├── lib/
│   └── mysql-connector-java-8.0.33.jar
└── README.md
```

## Running the Application

### Method 1: Using IDE
1. Open the project in your IDE
2. Locate `src/Main.java`
3. Right-click and select "Run Main.main()"

### Method 2: Using Command Line
1. Open terminal/command prompt
2. Navigate to the project directory
3. Compile the project:
   ```bash
   javac -cp "lib/mysql-connector-java-8.0.33.jar" -d bin src/**/*.java
   ```
4. Run the application:
   ```bash
   java -cp "bin:lib/mysql-connector-java-8.0.33.jar" Main
   ```
   
   **Windows users use semicolon instead:**
   ```cmd
   java -cp "bin;lib/mysql-connector-java-8.0.33.jar" Main
   ```

## How to Use

### First Time Setup
1. Launch the application
2. Click "Register" button
3. Enter username and password
4. Click "Register" to create account
5. Return to login screen

### Login
1. Enter your username and password
2. Click "Login"
3. Main dashboard will open

### Managing Notes
1. **Create Note**: Fill in title and content, click "Add Note"
2. **View Notes**: All your notes appear in the list
3. **Edit Note**: Select a note from the list, modify content, click "Update Note"
4. **Delete Note**: Select a note, click "Delete Note"
5. **Clear Form**: Click "Clear" to reset the form
6. **Logout**: Click "Logout" to return to login screen

## Database Schema

### Users Table
- `user_id` (INT, PRIMARY KEY, AUTO_INCREMENT)
- `username` (VARCHAR(50), UNIQUE, NOT NULL)
- `password` (VARCHAR(255), NOT NULL)
- `created_at` (TIMESTAMP)

### Notes Table
- `note_id` (INT, PRIMARY KEY, AUTO_INCREMENT)
- `user_id` (INT, FOREIGN KEY)
- `title` (VARCHAR(100), NOT NULL)
- `content` (TEXT, NOT NULL)
- `created_at` (TIMESTAMP)
- `updated_at` (TIMESTAMP)

## Troubleshooting

### Cannot connect to database
- Ensure XAMPP MySQL service is running
- Check if database `notes_db` exists in phpMyAdmin
- Verify connection credentials in `DatabaseConnection.java`

### ClassNotFoundException: com.mysql.cj.jdbc.Driver
- MySQL Connector/J is not in classpath
- Add the JAR file to your project libraries

### Port 3306 already in use
- Another MySQL instance is running
- Stop other MySQL services or change port in XAMPP

### Login fails even with correct credentials
- Check if users table has data
- Verify password matches exactly (case-sensitive)

## Development Notes
- Passwords are stored as plain text (for educational purposes only)
- In production, use password hashing (BCrypt, SHA-256)
- Add input validation for better security
- Implement session management for multi-user support

## Credits
- **Course**: DFP50273 - Integrative Programming and Technologies
- **Institution**: Polytechnic Sultan Mizan Zainal Abidin
- **Department**: Information and Communication Technology

## License
This project is created for educational purposes.

---

**Last Updated**: October 2025  
**Status**: Current and Maintained
