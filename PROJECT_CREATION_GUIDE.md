# Employee Management System - Project Creation Guide

This document outlines the step-by-step process to recreate the **Employee Management System** (EMS) project. This is a Java Servlet & JSP based application following the MVC architecture, managing employee data (CRUD operations) with a MySQL database.

## 1. Prerequisites
*   **JDK 1.8** or higher
*   **Apache Tomcat Server** (v9.0 or higher recommended)
*   **Eclipse IDE** (Enterprise Java and Web Developer edition) or similar
*   **MySQL Database** server
*   **MySQL JDBC Driver** (`mysql-connector-j-9.5.0.jar`)

---

## 2. Database Setup

Before creating the Java project, set up the database.

1.  Open your MySQL Workbench or Command Line.
2.  Execute the following SQL commands to create the database and table:

```sql
-- Create Database
CREATE DATABASE IF NOT EXISTS ems_db;
USE ems_db;

-- Create Table
CREATE TABLE IF NOT EXISTS employee (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    department VARCHAR(100),
    salary DECIMAL(10, 2)
);

-- (Optional) Insert Dummy Data
INSERT INTO employee (name, email, department, salary) VALUES 
('Alice Smith', 'alice@example.com', 'HR', 55000.00),
('Bob Jones', 'bob@example.com', 'IT', 75000.00);
```

---

## 3. Project Initialization

1.  **Open Eclipse**.
2.  Go to **File > New > Dynamic Web Project**.
3.  **Project Name**: `EmployeeManagementSystem`.
4.  **Target Runtime**: Select your Apache Tomcat version.
5.  **Dynamic Web Module Version**: 3.1 or higher.
6.  Click **Next** until you see the **Web Module** settings.
7.  Check **Generate web.xml deployment descriptor**.
8.  Click **Finish**.

---

## 4. Folder Structure Setup

Ensure your project follows this structure:

```
EmployeeManagementSystem/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── ems/
│       │           ├── controller/  (Servlets)
│       │           ├── dao/         (Data Access Objects)
│       │           ├── model/       (Entities/POJOs)
│       │           └── utility/     (DB Connection)
│       └── webapp/
│           ├── META-INF/
│           ├── WEB-INF/
│           │   ├── lib/
│           │   └── web.xml
│           └── index.jsp
```

---

## 5. Add Dependencies

1.  Download the **MySQL Connector/J** JAR file (e.g., `mysql-connector-j-9.5.0.jar`).
2.  Copy the jar file into the `src/main/webapp/WEB-INF/lib` folder.
3.  (Eclipse usually auto-detects jars in this folder. If not, right-click project > Build Path > Configure Build Path > Libraries > Add JARs... and select it).

---

## 6. Java Implementation

Create the following classes in `src/main/java`.

### A. Model (`com.ems.model`)

**File**: `Ems.java`
*   Define the `Ems` class with fields: `id` (int), `name` (String), `email` (String), `department` (String), `sallary` (double).
*   Generate Getters and Setters for all fields.

### B. Utility (`com.ems.utility`)

**File**: `DatabaseConfig.java`
*   Store database credentials.
```java
package com.ems.utility;

public class DatabaseConfig {
    public static final String jdbcURL = "jdbc:mysql://localhost:3306/ems_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    public static final String jdbcUsername = "root"; // Change if needed
    public static final String jdbcPassword = "root"; // Change if needed
}
```

**File**: `DatabaseConnection.java`
*   Create a static method `getConnection()` to return a `java.sql.Connection`.
*   Load the driver: `Class.forName("com.mysql.cj.jdbc.Driver");`.
*   Use `DriverManager.getConnection()` with config values.

### C. DAO Layer (`com.ems.dao`)

**File**: `EmsDAO.java` (Interface)
*   Define methods: `insert(Ems ems)`, `getAllEmployees()`, `deleteById(int id)`, `getById(int id)`, `update(Ems ems)`.

**File**: `EmsDAOImpl.java` (Implementation)
*   Implement `EmsDAO`.
*   Use `PreparedStatement` for all SQL operations (`INSERT`, `SELECT`, `DELETE`, `UPDATE`) to prevent SQL injection.
*   Manage connections using `try-with-resources` to ensure they close automatically.

### D. Controller (`com.ems.controller`)

**File**: `EmsController.java`
*   Extend `HttpServlet`.
*   Annotate with `@WebServlet("/EmsController")`.
*   **doGet()**: Handle `delete`, `edit`, and `list` (default) actions.
    *   For `list`: Fetch all employees -> `request.setAttribute("empList", list)` -> forward to `index.jsp`.
*   **doPost()**: Handle `insert` and `update` actions.
    *   Parse form parameters -> Create `Ems` object -> Call DAO -> `response.sendRedirect("EmsController")`.

---

## 7. Frontend Implementation

**File**: `src/main/webapp/index.jsp`

1.  Import `java.util.List` and `com.ems.model.Ems`.
2.  Include **Bootstrap 5** via CDN for styling.
3.  **Add Employee Form**:
    *   Form `action="EmsController"`, `method="post"`.
    *   Hidden input: `name="action" value="insert"`.
    *   Inputs for Name, Email, Department, Salary.
4.  **Employee List Table**:
    *   Retrieve `empList` from request attributes.
    *   Iterate and display rows.
    *   Add "Edit" and "Delete" buttons linking to `EmsController` with `action` and `id` parameters.
5.  **Edit Modal** (Conditional Logic):
    *   Check if `editEmp` attribute exists in request.
    *   If yes, display a Modal with a form pre-filled with employee data.
    *   Form `action="EmsController"`, `method="post"`.
    *   Hidden inputs: `name="action" value="update"`, `name="id" value="<%= editEmp.getId() %>`.

---

## 8. Deployment Descriptor

**File**: `src/main/webapp/WEB-INF/web.xml`

Ensure it contains the `welcome-file-list` pointing to `index.jsp`.

```xml
<?xml version="1.0" encoding="UTF-8"?>
<web-app xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xmlns="http://xmlns.jcp.org/xml/ns/javaee"
         xsi:schemaLocation="http://xmlns.jcp.org/xml/ns/javaee http://xmlns.jcp.org/xml/ns/javaee/web-app_3_1.xsd"
         version="3.1">
  <display-name>EmployeeManagementSystem</display-name>
  <welcome-file-list>
    <welcome-file>index.jsp</welcome-file>
  </welcome-file-list>
</web-app>
```

---

## 9. Running the Application

1.  Right-click the project in Eclipse.
2.  Select **Run As > Run on Server**.
3.  Choose your configured Tomcat server.
4.  The application should open at: `http://localhost:8080/EmployeeManagementSystem/`.
5.  The default page (`index.jsp`) might be empty initially. Access `http://localhost:8080/EmployeeManagementSystem/EmsController` to initialize the list view properly, or ensure `index.jsp` handles null lists gracefully (which it does in the provided code).

---
