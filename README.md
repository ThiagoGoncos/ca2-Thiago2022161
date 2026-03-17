# Garda Station Manager Web Application

## Project Overview

This project was developed as part of the **Commercial Solutions Design module** at **CCT College Dublin**.

The objective of the assignment was to design and implement a secure web application capable of managing information about Garda (Irish police) stations located in Dublin.

The system allows authenticated users to perform full **CRUD operations** (Create, Read, Update, Delete) on Garda station records through a web interface.

The application demonstrates the development of a **full-stack Java web application** using modern frameworks such as **Spring Boot**, **Spring MVC**, **Spring Security**, **JPA/Hibernate**, **Thymeleaf**, and **MySQL**.

A real-world dataset from the **Irish Government Open Data portal** was used and automatically imported into the system when the application starts.

The project focuses on applying best practices in:

- web application architecture
- secure authentication
- database management
- data import and parsing
- MVC separation of concerns
- maintainable and readable code

---

# System Architecture

The application follows the **Spring MVC layered architecture**.


Controller Layer
↓
Service Layer
↓
Repository Layer
↓
Database (MySQL)


Each layer has a specific responsibility:

### Controller Layer

Handles HTTP requests from the user interface and maps them to application logic.

Examples:

- AuthController
- GardaStationController

Responsible for:

- displaying views
- receiving form submissions
- redirecting users

---

### Service Layer

Contains the **business logic of the application**.

Examples:

- GardaStationService
- GardaStationServiceImpl
- UserService
- UserServiceImpl
- CustomUserDetailsService

Responsible for:

- data validation
- application logic
- authentication handling
- interaction between controllers and repositories

---

### Repository Layer

Handles **database access operations** using Spring Data JPA.

Examples:

- GardaStationRepository
- UserRepository
- RoleRepository

Repositories extend:


JpaRepository<Entity, ID>


This provides automatic implementations for common database operations such as:

- save()
- findAll()
- findById()
- delete()

---

# Database Structure

The application uses **MySQL** as the relational database.

Database name:


garda_db


Main tables:

### garda_stations

Stores Garda station information.

Fields include:

- id
- station_name
- address
- district
- county
- phone
- latitude
- longitude

The entity mapping is defined in the `GardaStation` class.

---

### user

Stores application users.

Fields:

- id
- name
- password (encrypted)

---

### role

Stores security roles.

Example roles:

- ROLE_ADMIN
- ROLE_USER

---

### user_roles

Join table that creates the **many-to-many relationship between users and roles**.

---

# Automatic CSV Data Import

The system includes a component called:


GardaStationCSVImporter


When the application starts, the importer:

1. Checks whether the database table already contains data
2. If empty, it loads a CSV dataset
3. Parses each line
4. Converts the data into `GardaStation` objects
5. Saves them into the database automatically

The dataset used:


garda-station-dublin-final.csv


This dataset contains **real Garda stations located in Dublin**.

Special handling was implemented to correctly parse CSV values that contain commas within quotes using a regular expression split.

---

# Security Implementation

The application implements authentication using **Spring Security**.

Security configuration is defined in:


SecurityConfig.java


Key features include:

- custom login page
- encrypted passwords using **BCrypt**
- protected routes requiring authentication
- logout functionality

Protected endpoints include:


/garda-stations/**


Public endpoints:


/login
/css/**
/js/**


Authentication is handled through a custom implementation of:


UserDetailsService


Implemented in:


CustomUserDetailsService


This service loads user data from the database and converts it into a format recognized by Spring Security.

---

# Default Admin User

When the application starts, the system automatically checks whether an admin user exists.

If not, it creates a default administrator account:


Username: CCT1234
Password: 54321


The password is encrypted using **BCrypt hashing** before being stored in the database.

---

# Web Interface

The user interface was built using **Thymeleaf templates**.

Templates included:

- login page
- station listing page
- station creation/edit form

Main pages:

### Login Page

Allows users to authenticate into the system.

Displays:

- login form
- error message for invalid credentials
- logout confirmation message

---

### Garda Station List

Displays all stations stored in the database in a structured table.

Features include:

- view all stations
- edit station
- delete station
- add new station

---

### Add / Edit Station Form

Allows users to:

- create new station entries
- update existing stations

Form validation is handled using **Spring validation and BindingResult**.

---

# Styling

The application includes a custom CSS file inspired by the **Garda website color palette**.

Design elements include:

- Garda dark blue headers
- gold accent borders
- styled tables
- button color coding for actions

Buttons:

- Add (blue)
- Edit (gold)
- Delete (red)

---

# Technologies Used

The project was built using the following technologies.

### Backend

- Java
- Spring Boot
- Spring MVC
- Spring Security
- Spring Data JPA
- Hibernate

### Frontend

- HTML
- Thymeleaf
- CSS

### Database

- MySQL

### Build Tool

- Maven

### Additional Tools

- CSV parsing with Java IO
- Regex-based CSV splitting
- BCrypt password hashing

---

# Key Features Implemented

This project demonstrates the implementation of several enterprise-level features.

### Secure Authentication

User login system with encrypted passwords.

### CRUD Operations

Full management of Garda station records:

- create
- read
- update
- delete

### Data Import Automation

CSV dataset automatically loaded when the application runs.

### MVC Architecture

Clear separation between:

- controllers
- services
- repositories

### Database Integration

MySQL integration using Spring Data JPA.

---

# Learning Outcomes

This project demonstrates several important full-stack development concepts:

- Spring Boot web application development
- MVC architecture
- relational database integration
- secure authentication with Spring Security
- password encryption
- JPA entity mapping
- repository-based data access
- server-side templating using Thymeleaf
- automated dataset import
- debugging real-world data issues
- separation of concerns in enterprise applications

These skills are fundamental for building scalable and secure enterprise web applications.

---

# Author

This project was developed by **Thiago Goncalves da Costa** as part of the **Bachelor of Science in Computing and Information Technology** at **CCT College Dublin**.

During my studies, I used the institutional GitHub account associated with my student email:

2022161@student.cct.ie

Since institutional accounts and student emails may be deactivated after graduation, this repository was migrated to my personal GitHub account:

https://github.com/ThiagoGoncos

This ensures long-term preservation of the project, commit history, and academic work completed during the degree program.