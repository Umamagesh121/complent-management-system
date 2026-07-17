# Software Requirement Specification (SRS)

## Project Name

Complaint Management System


---

# 1. Introduction

The Complaint Management System is a web-based application that allows users to submit complaints and enables administrators to manage, track, and resolve complaints efficiently.

The system replaces manual complaint handling with a centralized digital platform.


---

# 2. Problem Statement

Traditional complaint management systems involve:

- Manual complaint registration
- Difficulty tracking complaint status
- Lack of transparency
- Delayed response time
- Poor communication between users and administrators

This project solves these problems by providing an automated complaint management platform.


---

# 3. Objectives

The main objectives are:

- Create an online complaint submission system
- Provide complaint tracking facilities
- Reduce manual paperwork
- Improve response time
- Maintain complaint history
- Provide secure role-based access


---

# 4. Scope of the System

The system supports:

## User

- Register account
- Login securely
- Submit complaints
- Track complaint status
- View complaint history
- Receive notifications


## Administrator

- Manage users
- View complaints
- Assign complaints
- Update complaint status
- Manage categories
- Monitor system activities


---

# 5. User Roles

## 5.1 User

Responsibilities:

- Create account
- Submit complaints
- View complaint progress
- Update personal details


## 5.2 Admin

Responsibilities:

- Manage system users
- Handle complaints
- Assign complaints
- Generate reports


---

# 6. Functional Requirements


## Authentication Module

The system shall:

- Allow user registration
- Allow login using email and password
- Generate JWT authentication token
- Provide secure access


---

## User Module

The system shall:

- Store user information
- Display user profile
- Allow profile updates
- Allow password changes


---

## Complaint Module

The system shall:

- Create complaints
- Store complaint details
- Assign categories
- Track complaint status
- Update complaint progress
- Maintain complaint history


---

## Notification Module

The system shall:

- Generate notifications
- Display notifications to users
- Mark notifications as read


---

## Admin Module

The system shall:

- Display dashboard statistics
- Manage complaints
- Manage users
- Assign complaints
- Update complaint status


---

# 7. Non Functional Requirements


## Security

- JWT authentication
- Password encryption
- Role-based authorization


## Performance

- Fast API response
- Efficient database queries
- Optimized frontend loading


## Reliability

- Error handling
- Data validation
- Database consistency


## Maintainability

- Layered architecture
- Clean coding standards
- Modular design


## Scalability

- Support increasing users
- Support additional features


---

# 8. Hardware Requirements


Minimum:

Processor:

Intel i3 / AMD equivalent


RAM:


4 GB


Storage:


10 GB Free Space



---

# 9. Software Requirements


Operating System:


Windows / Linux / MacOS



Backend:


Java 17
Spring Boot
Maven



Frontend:


HTML5
CSS3
JavaScript
Bootstrap



Database:


MySQL 8.0



Development Tools:


IntelliJ IDEA
VS Code
Postman
Git



---

# 10. Use Cases


## Use Case 1: User Registration


Actor:


User



Flow:


User opens registration page

↓

Enter details

↓

System validates data

↓

Account created



---

## Use Case 2: Submit Complaint


Actor:


User



Flow:


Login

↓

Open Complaint Form

↓

Enter Complaint Details

↓

Submit

↓

Complaint Saved



---

## Use Case 3: Resolve Complaint


Actor:


Admin



Flow:


Admin views complaint

↓

Assign complaint

↓

Update status

↓

User receives notification



---

# 11. Database Entities


Main Entities:


User

Role

Department

Category

Complaint

Comment

Notification

Attachment

AuditLog

RefreshToken

PasswordResetToken



---

# 12. Future Enhancements


Future versions may include:

- AI complaint classification
- Mobile application
- Email notification
- SMS alerts
- Chatbot support
- Cloud deployment
- Data analytics dashboard


---

# Document Information


Project:

Complaint Management System


Version:

1.0


Developer:

Umamageshwaran A