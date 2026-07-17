File Location
ComplaintManagementSystem/docs/API_Documentation.md
API_Documentation.md
# REST API Documentation

## Project Name

Complaint Management System

Version:

1.0


---

# 1. API Overview

The Complaint Management System provides REST APIs for:

- User Authentication
- User Management
- Complaint Management
- Comment Management
- Notification Management
- Admin Operations


Base URL:


http://localhost:8080/api



---

# 2. Authentication

The application uses JWT (JSON Web Token) authentication.

After successful login, the server returns a JWT token.

For protected APIs add the token in the request header.


## Authorization Header


Authorization: Bearer <JWT_TOKEN>



Example:


Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...



---

# 3. Authentication APIs

## 3.1 Register User


### Endpoint


POST /auth/register



### Description

Create a new user account.


### Request Body

```json
{
    "fullName": "John Doe",
    "email": "john@gmail.com",
    "password": "password123",
    "phone": "9876543210"
}
Response
{
    "message": "User registered successfully"
}
Status Codes
Code	Description
201	User Created
400	Validation Error
409	Email Already Exists
3.2 Login User
Endpoint
POST /auth/login
Request Body
{
    "email":"john@gmail.com",
    "password":"password123"
}
Response
{
    "token":"jwt_token",
    "userId":1,
    "role":"USER"
}
Status Codes
Code	Description
200	Login Success
401	Invalid Credentials
4. User APIs
4.1 Get User Profile
Endpoint
GET /users/profile/{id}
Headers
Authorization: Bearer token
Response
{
    "id":1,
    "fullName":"John Doe",
    "email":"john@gmail.com",
    "phone":"9876543210"
}
Status Codes
Code	Description
200	Success
404	User Not Found
4.2 Update User Profile
Endpoint
PUT /users/profile/{id}
Request Body
{
    "fullName":"John Smith",
    "phone":"9999999999"
}
Response
{
    "message":"Profile updated successfully"
}
4.3 Change Password
Endpoint
PUT /users/change-password/{id}
Request
{
    "currentPassword":"old123",
    "newPassword":"new123"
}
Response
{
    "message":"Password changed successfully"
}
5. Complaint APIs
5.1 Create Complaint
Endpoint
POST /complaints/user/{userId}
Request Body
{
    "title":"Internet Issue",
    "description":"WiFi is not working",
    "categoryId":1,
    "priority":"HIGH"
}
Response
{
    "id":1,
    "title":"Internet Issue",
    "status":"OPEN",
    "priority":"HIGH"
}
Status Codes
Code	Description
201	Complaint Created
400	Invalid Data
5.2 Get All Complaints
Endpoint
GET /complaints
Response
[
 {
   "id":1,
   "title":"Internet Issue",
   "status":"OPEN"
 }
]
5.3 Get Complaint By ID
Endpoint
GET /complaints/{id}
Response
{
"id":1,
"title":"Internet Issue",
"description":"WiFi not working",
"status":"OPEN"
}
5.4 Update Complaint Status
Endpoint
PUT /complaints/{id}/status
Parameter
status=RESOLVED
Response
{
"id":1,
"status":"RESOLVED"
}
5.5 Delete Complaint
Endpoint
DELETE /complaints/{id}
Response
Complaint deleted successfully
6. Comment APIs
Add Comment

Endpoint:

POST /comments/{complaintId}

Request:

{
 "message":"Working on this issue"
}

Response:

{
 "message":"Comment added"
}
7. Notification APIs
Get User Notifications

Endpoint:

GET /notifications/user/{userId}

Response:

[
{
"id":1,
"message":"Complaint resolved",
"read":false
}
]
Mark Notification Read

Endpoint:

PUT /notifications/{id}/read

Response:

{
"message":"Notification marked as read"
}
8. Admin APIs
8.1 Dashboard

Endpoint:

GET /admin/dashboard

Response:

{
"totalUsers":100,
"totalComplaints":250,
"resolvedComplaints":200
}
8.2 Get All Users

Endpoint:

GET /admin/users

Response:

[
{
"id":1,
"name":"John Doe",
"email":"john@gmail.com"
}
]
8.3 Get All Complaints

Endpoint:

GET /admin/complaints

Response:

[
{
"id":1,
"title":"Network Issue",
"status":"OPEN"
}
]
8.4 Assign Complaint

Endpoint:

PUT /admin/complaints/{id}/assign

Parameter:

staffId=2

Response:

{
"message":"Complaint assigned successfully"
}
8.5 Admin Update Complaint Status

Endpoint:

PUT /admin/complaints/{id}/status

Parameter:

status=RESOLVED

Response:

{
"status":"RESOLVED"
}
9. Error Response Format

All errors follow this format:

{
    "timestamp":"2026-07-16",
    "status":404,
    "error":"Not Found",
    "message":"Complaint not found"
}
10. HTTP Status Codes
Status	Meaning
200	OK
201	Created
204	No Content
400	Bad Request
401	Unauthorized
403	Forbidden
404	Not Found
500	Server Error
11. Postman Testing Steps
Step 1

Start Spring Boot:

mvn spring-boot:run
Step 2

Register User

POST /auth/register
Step 3

Login

POST /auth/login
Step 4

Copy JWT Token

Step 5

Add Header:

Authorization : Bearer Token
Step 6

Test Protected APIs

12. API Module Summary
Module	Endpoints
Authentication	2
User	3
Complaint	5
Comment	1
Notification	2
Admin	5

Total APIs:

18 REST Endpoints
Developer