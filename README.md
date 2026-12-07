# Library Management System

A desktop-based Library Management System built using Java Swing, JDBC, and MySQL.

## Features
- Dashboard with book statistics
- Add, update, delete, and search books
- View all books
- Add, update, delete, and search members
- View all registered members
- MySQL database connectivity
- User-friendly graphical interface

## Technologies Used
- Java
- Java Swing
- JDBC
- MySQL
- VS Code

## Project Structure
```text
LibraryManagementSystem/
├── lib/
├── .vscode/
└── src/
    ├── DBConnection.java
    ├── Dashboard.java
    ├── BookManagement.java
    └── MemberManagement.java
```

## Setup
1. Install JDK and MySQL.
2. Create a database named `library_db`.
3. Create the required `books` and `members` tables.
4. Add MySQL Connector/J to the `lib` folder.
5. Set the `DB_PASSWORD` environment variable to your MySQL password.
6. Open the project in VS Code and run `Dashboard.java`.

## Author
Developed as a Java application project.
