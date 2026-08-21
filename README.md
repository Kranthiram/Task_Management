# Task Management System

A backend application developed using Java and Spring Boot for managing company projects, employees, issues, boards, sprints, and project-related activities.

## Technologies Used

- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- MySQL
- JWT Authentication
- Maven

## Features Implemented

### Authentication & Security
- User Registration
- User Login
- JWT Authentication
- Password Encryption using BCrypt
- Forgot Password
- Reset Password
- Logout with Token Blocking

### Role-Based Access Control
The application supports multiple user roles:

- ADMIN
- MANAGER
- DEVELOPER
- TESTER
- DEVOPS
- SUPPORT

Permissions are managed using Role-Based Access Control (RBAC).

### Project Management
- Create Project
- View Projects
- Update Project
- Delete Project
- Add Members to Projects
- Assign Roles to Project Members
- Validate Project Membership

### Issue Management
- Create Issues
- View Issues
- Update Issue Status
- Assign Issues
- Search and Filter Issues
- Add Labels
- Add Comments
- Delete Comments
- Issue Permission Validation

### Board Management
- Create Boards
- Create and Manage Board Columns
- Add Issues to Boards
- Move Board Cards
- Reorder Cards
- Delete Boards, Columns, and Cards

### Sprint Management
- Create Sprints
- Manage Sprint States

## Security

The application uses:

- JWT-based authentication
- Spring Security
- Role-Based Permissions
- Project Membership Validation
- BCrypt password encryption

## Project Development

The initial backend modules were developed during the internship training. The mentor explained the project structure and implementation up to the Board Management module.

Additional backend features and improvements, including RBAC, JWT security integration, project membership validation, permission-based access control, issue enhancements, and other modules, were implemented and extended independently as part of improving the project.

## GitHub Repository

[View the Project Repository](https://github.com/Kranthiram/Task_Management)

## Internship

This project was developed as part of my Java Full Stack Internship.
