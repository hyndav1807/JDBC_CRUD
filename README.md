# JDBC CRUD App in Java

This is a simple **Java console application** that demonstrates how to perform **CRUD operations (Create, Read, Update, Delete)** using:

- Java 8
- MySQL database
- JDBC (Java Database Connectivity)
- DAO (Data Access Object) design pattern

---

## 🛠 Features

- ✅ Add new users to the database
- 📋 View all users
- ✏️ Update user email
- ❌ Delete users by ID
- 🎛 Interactive menu via terminal

---

## 💾 Tech Stack

| Tool         | Used For                  |
|--------------|---------------------------|
| Java 8       | Application logic         |
| MySQL        | Relational database       |
| JDBC Driver  | Java ↔ MySQL connection   |
| Eclipse / VS Code | IDEs for development |
| Git & GitHub | Version control           |

---

## 🗃 Database Schema

Table: `users`

```sql
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    email VARCHAR(50)
);
