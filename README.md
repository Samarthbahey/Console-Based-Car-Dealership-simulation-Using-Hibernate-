🚗 Car Dealership Management System
📌 Overview

The Car Dealership Management System is a Java-based application developed using Hibernate ORM to manage and organize the operations of a car dealership. The system models real-world dealership activities such as managing cars, customers, employees, and suppliers, all connected to a central dealership entity.

This project focuses on demonstrating how Java objects are mapped to relational database tables using Hibernate.

🏢 System Description

At the core of the system is the Dealership, which acts as the central hub. All other components—cars, customers, departments, and suppliers—are associated with this dealership.

The application is designed to simulate real-world dealership operations such as inventory management, customer handling, employee management, and supplier coordination.

🧩 Main Components
🚘 Car

Represents vehicles available in the dealership. It includes details such as brand, model, type, price, and available stock. Each car is associated with a dealership.

👤 Customer

Stores customer information along with booking and purchase details. It also tracks payment status, booking status, and delivery status.

🏬 Department

Represents employees working in the dealership, including their roles, names, and salaries.

📦 Supplier

Manages supplier information, including supplied products, billing details, payment tracking, and supply status.

🏢 Dealership

Acts as the central entity that connects all other components. It maintains collections of cars, customers, departments, and suppliers.

🔗 Relationships

The project uses Hibernate relationships to model real-world associations:

A single dealership can have multiple cars, customers, departments, and suppliers.
Each car, customer, department, and supplier is linked to one dealership.

This establishes a structured and interconnected data model.

⚙️ Technologies Used
Java
Hibernate ORM
JPA (Java Persistence API)
Relational Database (MySQL or Oracle)
Maven
🚀 Features
Manage dealership information
Maintain car inventory and stock details
Handle customer bookings and purchases
Track employee roles and salaries
Manage supplier and billing information
Store and retrieve data using Hibernate
🎯 Objective

The primary objective of this project is to understand and implement:

Object-Relational Mapping (ORM)
Entity relationships in Hibernate
Data persistence using Java
Real-world system design using backend technologies
🧠 Learning Outcomes
Understanding how Java objects map to database tables
Implementing one-to-many and many-to-one relationships
Managing database transactions using Hibernate
Designing a structured backend system
Working with multiple interconnected entities
📌 Conclusion

This project provides a practical understanding of how a real-world dealership system can be implemented using Hibernate. It demonstrates effective data management, entity relationships, and backend design principles in Java.
