# Student Management System

A console-based Student Management System developed using Java, JDBC, and MySQL.

## Features

- Admin Login
- Add Student
- View Students
- Update Student
- Delete Student

## Technologies Used

- Java
- JDBC
- MySQL
- VS Code

## Database

### Admin Table

| Column | Type |
|--------|------|
| username | VARCHAR |
| password | VARCHAR |

### Student Table

| Column | Type |
|--------|------|
| id | INT (AUTO_INCREMENT) |
| name | VARCHAR |
| department | VARCHAR |
| year | INT |
| email | VARCHAR |
| phone | VARCHAR |

## Project Structure

```
src/
│── DBconnection.java
│── Login.java
│── Student.java
│── StudentDAO.java
│── Main.java
```

## How to Run

1. Create the `studentdb` database.
2. Create the `admin` and `student` tables.
3. Update the database credentials in `DBconnection.java`.
4. Run `Main.java`.

## Future Improvements

- Search Student
- GUI using JavaFX
- Input Validation
- Export Student Details