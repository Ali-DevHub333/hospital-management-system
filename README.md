# Hospital Management System

## Overview

The Hospital Management System is a Java-based desktop application developed as a Final Semester Project for the Object-Oriented Programming (CS-212) course. The system is designed to streamline hospital operations by managing patients, doctors, appointments, prescriptions, billing, room allocation, and staff records through a modern graphical user interface.

The project demonstrates the practical implementation of Object-Oriented Programming concepts such as inheritance, encapsulation, abstraction, polymorphism, interfaces, and modular software design.

---

## Features

### Patient Management

* Add, update, delete, and search patient records
* Maintain patient details and medical information
* Generate unique patient IDs

### Doctor Management

* Register and manage doctor information
* Store specialization details
* View doctor records

### Appointment Management

* Schedule appointments
* Manage appointment records
* Link patients with doctors

### Prescription Management

* Create and manage prescriptions
* Track prescribed medicines and treatments

### Billing System

* Generate patient bills
* Calculate treatment costs
* Maintain billing history

### Room Management

* Allocate rooms to patients
* Monitor room availability
* Manage room information

### Staff Management

* Add and manage hospital staff
* Maintain employee records

### Dashboard

* Centralized system overview
* Quick access to all modules

---

## Technologies Used

### Programming Language

* Java

### GUI Framework

* Java Swing

### Database

* MySQL

### Development Tools

* Eclipse IDE / IntelliJ IDEA
* MySQL Workbench

### Database Connectivity

* JDBC (Java Database Connectivity)

---

## Object-Oriented Programming Concepts Implemented

### Encapsulation

* Private data members with public getters and setters

### Inheritance

* Common functionality shared through parent classes

### Polymorphism

* Method overriding and dynamic behavior

### Abstraction

* Abstract classes and interfaces

### Modular Design

* Separate packages for Models, UI, Database, and Utilities

---

## Project Structure

```text
HospitalManagementSystem/
│
├── src/
│   ├── database/
│   ├── models/
│   ├── ui/
│   ├── util/
│   └── main/
│
├── screenshots/
├── docs/
├── README.md
└── database.sql
```

---

## Main Modules

* Dashboard Panel
* Appointment Panel
* Billing Panel
* Doctor Panel
* Patient Panel
* Prescription Panel
* Room Panel
* Staff Panel
* Sidebar Navigation
* Theme Management
* ID Generator Utility

---

## Database Design

The system uses MySQL for persistent data storage.

Major entities include:

* Patients
* Doctors
* Appointments
* Prescriptions
* Bills
* Rooms
* Staff

Relationships between entities are maintained using primary and foreign keys.

---

## Installation Guide

### Clone the Repository

```bash
git clone https://github.com/your-username/hospital-management-system.git
```

### Open the Project

Import the project into:

* Eclipse
* IntelliJ IDEA
* NetBeans

### Configure MySQL

1. Create a database:

```sql
CREATE DATABASE hospital_management;
```

2. Import the provided SQL file.

3. Update database credentials inside the database configuration class.

Example:

```java
String url = "jdbc:mysql://localhost:3306/hospital_management";
String username = "root";
String password = "your_password";
```

### Add MySQL JDBC Driver

Download MySQL Connector/J and add it to the project's build path.

### Run the Project

Execute the main class:

```java
Main.java
```

---

## Screenshots

Add screenshots inside the `screenshots` folder and reference them here:

### Dashboard

![Dashboard](screenshots/dashboard.png)

### Patient Management

![Patient](screenshots/patient.png)

### Doctor Management

![Doctor](screenshots/doctor.png)

### Billing System

![Billing](screenshots/billing.png)

---

## Learning Outcomes

This project helped in understanding:

* Object-Oriented Programming
* Java Swing GUI Development
* Database Design
* JDBC Connectivity
* Software Architecture
* CRUD Operations
* Event-Driven Programming

---

## Future Improvements

* User Authentication System
* Role-Based Access Control
* PDF Report Generation
* Email Notifications
* Online Appointment Booking
* Cloud Database Integration
* Data Analytics Dashboard

---

## Author

**Ali Parwiz**

BS Computer Science

Department of Computing

Final Semester Project – CS-212 Object-Oriented Programming

---

## License

This project is developed for educational purposes and academic learning.
