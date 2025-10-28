# 🧾 Expense Tracker (Maven Edition)

## 🧩 Description
A simple **Java console application** that tracks and manages daily expenses using a **PostgreSQL database (via JDBC and Connection Pooling)**.  
This project demonstrates how to perform **CRUD operations (Create, Read, Update, Delete)** efficiently while maintaining **modular design**, **logging**, and **configuration management** using **Maven**.

The system allows users to:
- Add new expenses
- View all recorded expenses
- Update existing expenses
- Delete expenses

All interactions are done through a **menu-driven console interface**.

---

## 💡 Concepts Used
- **JDBC** for database operations
- **Apache Commons DBCP2** for connection pooling
- **SLF4J** for structured logging
- **External Configuration** through `config.properties`
- **PostgreSQL** for data persistence
- **Maven** for dependency management
- Modular design using multiple classes:
    - `Expense.java` – defines the Expense model
    - `ExpenseDAO.java` – performs database operations
    - `ExpenseService.java` – handles business logic
    - `DBUtil.java` and `ConfigReader.java` – manage database connections and configurations
    - `App.java` – provides a menu-driven console interface
- Error handling for SQL and I/O exceptions

---

## ⚙️ Features
- **Add Expense** – record a new expense with category, amount, and date
- **View Expenses** – display all stored expenses
- **Update Expense** – modify the amount of an existing expense by ID
- **Delete Expense** – remove an expense record from the database
- Menu-driven **console interface** with input validation
- Database connection pooling for optimized performance
- Logs every database operation using SLF4J

---

## 🧑‍💻 Developed By
**Name:** Sajid Hussain  
**Project:** 🧾 Expense Tracker (Maven Edition)  
**Language:** ☕ Java  
**Date:** 27 October 2025
