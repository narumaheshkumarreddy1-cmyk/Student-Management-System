# Java Student Management System

A beginner-friendly Java console application that connects to MySQL using JDBC.

## Project Structure

- `src/Main.java` - Main application class with menu and user interaction.
- `src/DBConnection.java` - Database connection helper using JDBC.
- `src/Student.java` - Student model class.
- `src/StudentDAO.java` - Data access object for CRUD operations using PreparedStatement.
- `studentdb.sql` - SQL script to create database and table.
- `.gitignore` - Files to ignore when pushing to GitHub.

## MySQL Database SQL Code

```sql
CREATE DATABASE IF NOT EXISTS studentdb;
USE studentdb;

CREATE TABLE IF NOT EXISTS students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    course VARCHAR(100) NOT NULL,
    marks INT NOT NULL,
    attendance INT NOT NULL
);
```

## JDBC Driver Setup

1. Download the MySQL Connector/J driver from the MySQL website or Maven Central.
2. Place the `mysql-connector-java-5.1.49.jar` file into the `lib/` folder in the project.
3. If you use a different driver version, update the jar name in the run command.

## Configure Database Credentials

Edit `src/DBConnection.java` and change:

```java
private static final String USER = "root";
private static final String PASSWORD = "password";
```

Update `USER`, `PASSWORD`, and optionally the JDBC URL if your database host or port differs.

## How to Compile and Run in VS Code

First make sure your MySQL server is running on localhost and listening on port `3306`.

Then run these commands from the project root:

```powershell
javac -cp "lib/*" -d bin src\*.java
java -cp "bin;lib/*" Main
```

Or simply run the helper batch file:

```powershell
run.bat
```

If you do not use a `lib` folder, replace `lib/*` with the path to your JDBC driver JAR.

## MySQL Server Troubleshooting

- If the app prints `Communications link failure`, the local MySQL server is not running or is not reachable.
- Start MySQL using the service manager, XAMPP, WAMP, or `mysqld`.
- Verify that port `3306` is open on localhost.
- If MySQL uses different credentials, update `src/DBConnection.java`.

## Sample Output

```
=== Student Management System ===

Menu:
1. Add Student
2. View All Students
3. Search Student by ID
4. Update Student Marks
5. Delete Student
6. Exit Program
Enter your choice: 1

Enter new student details:
Name: Alice
Course: Java
Marks: 88
Attendance: 92
Student added successfully.

Menu:
1. Add Student
2. View All Students
3. Search Student by ID
4. Update Student Marks
5. Delete Student
6. Exit Program
Enter your choice: 2

All students:
ID: 1 | Name: Alice | Course: Java | Marks: 88 | Attendance: 92
```

## GitHub Push Commands

```powershell
git init
git add .
git commit -m "Add Java Student Management System with JDBC and MySQL"
git branch -M main
git remote add origin <YOUR_GITHUB_REPO_URL>
git push -u origin main
```

## Notes

- Ensure MySQL server is running before launching the app.
- Create the `studentdb` database and `students` table using `studentdb.sql` or let the program create the table automatically.
- Use exception handling in the code for safe database operations.
