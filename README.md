# Complaint Management System

A full-stack web application designed to digitally manage complaints in an organization.
The system allows users to submit complaints, track their status, receive notifications, and enables administrators to manage, assign, and resolve complaints efficiently.

---

# 🚀 Project Overview

The Complaint Management System reduces manual complaint handling by providing a centralized platform where users and administrators can communicate effectively.

Users can raise complaints and monitor progress, while administrators can manage users, categories, complaints, and resolutions through an admin dashboard.

---

# 🎯 Objectives

* Provide an online complaint registration system
* Reduce manual complaint processing
* Improve complaint tracking and transparency
* Provide role-based access control
* Maintain complaint history and audit records
* Improve communication between users and administrators

---

# ✨ Features

## 👤 User Module

* User Registration
* User Login
* JWT Based Authentication
* Submit Complaints
* View Complaint Status
* Track Complaint History
* Update Profile
* Change Password
* Receive Notifications
* Add Comments

---

## 🔐 Admin Module

* Admin Login
* Dashboard Statistics
* Manage Users
* Manage Complaints
* Assign Complaints
* Update Complaint Status
* Manage Categories
* View Reports
* Monitor Complaint Activities

---

# 🛠️ Technology Stack

## Backend

* Java 17
* Spring Boot
* Spring Security
* JWT Authentication
* Spring Data JPA
* Hibernate ORM
* Maven

## Frontend

* HTML5
* CSS3
* JavaScript
* Bootstrap 5

## Database

* MySQL

## Testing

* JUnit 5
* Mockito
* MockMvc
* H2 Database
* Postman

## Development Tools

* IntelliJ IDEA / Eclipse
* Visual Studio Code
* MySQL Workbench
* Git & GitHub

---

# 🏗️ System Architecture

```
                Client Layer

        HTML + CSS + JavaScript
                 |
                 |
                 ↓

             REST API Layer

          Spring Boot Controllers
                 |
                 |
                 ↓

            Business Layer

             Service Classes
                 |
                 |
                 ↓

          Data Access Layer

          Spring Data JPA
                 |
                 |
                 ↓

              Database

                MySQL

```

---

# 📂 Project Structure

```
ComplaintManagementSystem

│
├── backend
│
│── src/main/java/com/cms
│
│   ├── controller
│   │
│   ├── service
│   │
│   ├── repository
│   │
│   ├── entity
│   │
│   ├── dto
│   │
│   ├── security
│   │
│   └── config
│
│
├── frontend
│
│   ├── index.html
│   ├── login.html
│   ├── dashboard.html
│   │
│   ├── css
│   │
│   └── js
│
│
├── database
│
│   └── complaint_management.sql
│
│
└── docs

    ├── SRS_Document.md
    ├── API_Documentation.md
    ├── ER_Diagram.png
    ├── UseCase_Diagram.png
    └── Deployment_Guide.md

```

---

# 🗄️ Database Design

Database Name:

```
complaint_management
```

Main Tables:

```
users
roles
departments
categories
complaints
comments
notifications
attachments
audit_logs
password_reset_tokens
refresh_tokens
```

---

# ⚙️ Installation Guide

## Step 1: Clone Repository

```bash
git clone https://github.com/yourusername/ComplaintManagementSystem.git
```

---

## Step 2: Configure Database

Create MySQL Database:

```sql
CREATE DATABASE complaint_management;
```

---

## Step 3: Update Application Properties

File:

```
backend/src/main/resources/application.properties
```

Configuration:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/complaint_management

spring.datasource.username=root

spring.datasource.password=root

spring.jpa.hibernate.ddl-auto=update

spring.jpa.show-sql=true
```

---

## Step 4: Run Backend

Navigate to backend folder:

```bash
cd backend
```

Run Spring Boot:

```bash
mvn spring-boot:run
```

Application URL:

```
http://localhost:8080
```

---

# 🌐 Frontend Setup

Open:

```
frontend/index.html
```

Run using:

* VS Code Live Server
* Any Web Browser

---

# 🔑 Authentication

The project uses JWT authentication.

Login response:

```json
{
 "token":"your_jwt_token"
}
```

Use token in API requests:

```
Authorization: Bearer your_jwt_token
```

---

# 🔗 API Endpoints

## Authentication API

Register:

```
POST /api/auth/register
```

Login:

```
POST /api/auth/login
```

---

## User API

Get Profile:

```
GET /api/users/profile/{id}
```

Update Profile:

```
PUT /api/users/profile/{id}
```

Change Password:

```
PUT /api/users/change-password/{id}
```

---

## Complaint API

Create Complaint:

```
POST /api/complaints/user/{userId}
```

Get All Complaints:

```
GET /api/complaints
```

Get Complaint By ID:

```
GET /api/complaints/{id}
```

Update Status:

```
PUT /api/complaints/{id}/status
```

Delete Complaint:

```
DELETE /api/complaints/{id}
```

---

## Admin API

Dashboard:

```
GET /api/admin/dashboard
```

Users:

```
GET /api/admin/users
```

Complaints:

```
GET /api/admin/complaints
```

Assign Complaint:

```
PUT /api/admin/complaints/{id}/assign
```

---

# 🧪 Testing

Run all test cases:

```bash
mvn test
```

Testing Coverage:

```
✅ Repository Testing

✅ Service Testing

✅ Controller Testing

✅ JWT Security Testing

✅ Integration Testing

```

---

# 📸 Screenshots

Add screenshots here:

```
docs/screenshots/

├── login.png
├── dashboard.png
├── complaint.png
└── admin-dashboard.png
```

---

# 🚀 Future Enhancements

* AI Based Complaint Classification
* Mobile Application
* Email Notification System
* SMS Alerts
* Chatbot Support
* Cloud Deployment
* Advanced Analytics Dashboard

---

# 👨‍💻 Developer

**Umamageshwaran A**

Java Full Stack Developer

Skills:

```
Java
Spring Boot
Spring Security
MySQL
JavaScript
HTML
CSS
Bootstrap
Git
GitHub
```

---

# 📄 License

This project is developed for educational and portfolio purposes.
