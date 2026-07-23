# Student Skill Exchange Platform

A Java-based web application that enables students to connect, share, and exchange skills within their institution. The platform allows users to register, showcase their skills, discover peers with complementary expertise, and collaborate through a secure and user-friendly interface.

---

## Features

- User Registration & Login
- Secure Authentication
- Create, Update & Delete Skill Listings
- Browse Available Skills
- Student Profile Management
- Database-Driven CRUD Operations
- Input Validation
- Exception Handling
- Responsive Interface

---

## 🛠️ Tech Stack

### Backend
- Java
- JDBC
- Java Servlets

### Frontend
- HTML5
- CSS3
- JavaScript
- JSP

### Database
- MySQL

### Server
- Apache Tomcat

### Tools
- Eclipse IDE
- Git
- GitHub

---

## 📂 Project Structure

```
StudentSkillExchange/
│
├── src/
│   ├── dao/
│   ├── model/
│   ├── servlet/
│   ├── util/
│
├── WebContent/
│   ├── css/
│   ├── images/
│   ├── js/
│   ├── WEB-INF/
│   ├── index.jsp
│
├── database/
│   └── schema.sql
│
├── .classpath
├── .project
└── README.md
```

---

## ⚙️ Installation

### Clone the Repository

```bash
git clone https://github.com/your-username/StudentSkillExchange.git
```

### Open in Eclipse

Import the project as an **Existing Dynamic Web Project**.

### Configure Database

1. Install MySQL.
2. Create a database named:

```sql
student_skill_exchange
```

3. Execute the SQL script provided in the `database` folder.

### Update Database Credentials

Modify the JDBC configuration:

```java
String url = "jdbc:mysql://localhost:3306/student_skill_exchange";
String username = "your_username";
String password = "your_password";
```

### Deploy

- Configure Apache Tomcat in Eclipse.
- Add the project to the server.
- Run the application.

---

## Concepts Demonstrated

- Object-Oriented Programming (OOP)
- JDBC Connectivity
- Java Servlets
- MVC Architecture
- CRUD Operations
- SQL Queries
- Session Management
- Exception Handling
- Database Design
- Client-Server Architecture

---

## 📸 Screenshots

> Add screenshots of:

- Home Page
- Login Page
- Registration Page
- Dashboard
- Skill Listing Page
- Add Skill Page

---

## Future Enhancements

- Skill Search Filters
- Student Messaging System
- Email Verification
- Password Reset
- Profile Picture Upload
- Skill Recommendations
- Admin Dashboard
- Notifications
- REST API Integration
- Spring Boot Migration

---

## Author

**Ananya M**

GitHub: https://github.com/ananyamahesh511

LinkedIn: https://linkedin.com/in/your-linkedin-profile

---

