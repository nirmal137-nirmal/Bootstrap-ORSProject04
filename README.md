# Online Result System (ORS) – Project 04

<p align="center">

  **A Java-Based Web Application for Academic Result Management**

  ![Java](https://img.shields.io/badge/Java-21-orange)
  ![JSP](https://img.shields.io/badge/Frontend-JSP-blue)
  ![Servlet](https://img.shields.io/badge/Backend-Java%20Servlets-green)
  ![MySQL](https://img.shields.io/badge/Database-MySQL-blue)
  ![Bootstrap](https://img.shields.io/badge/UI-Bootstrap-purple)
  ![Tomcat](https://img.shields.io/badge/Server-Apache%20Tomcat-yellow)

</p>

## 📌 Project Overview

The **Online Result System (ORS)** is a web-based academic management application developed using Java technologies. It simplifies the management of student academic records, faculty information, courses, subjects, and examination results.

The application provides a centralized platform where administrators can manage academic data, faculty members can handle student-related information, and students can access their marksheets.

The project follows the **MVC (Model-View-Controller) architecture** and implements the **Front Controller Design Pattern** to maintain clean code structure, centralized request handling, and better maintainability.

## 🎯 Project Objectives

- Digitize the academic result management process.
- Reduce manual work and paperwork.
- Maintain centralized student and academic records.
- Provide secure login and role-based access.
- Generate student marksheets and reports.
- Improve data accuracy and accessibility.

## ✨ Key Features

### 1. User Authentication & Authorization
- User login and logout.
- Role-based access control.
- Session management.
- Authentication and authorization.

### 2. Academic Management
- Student Management.
- Faculty Management.
- College Management.
- Course Management.
- Subject Management.
- Marksheet Management.
- User and Role Management.

### 3. CRUD Operations
- Add new records.
- Update existing records.
- Delete single or multiple records.
- Search records.
- Pagination for record listing.

### 4. Advanced Features
- Database transaction management.
- Connection pooling using C3P0.
- Custom exception handling.
- Logging using Log4j2.
- Input validation.
- Email functionality using Jakarta Mail.
- Photo upload functionality.
- PDF report generation using JasperReports.
- English and Hindi language support.

### 5. DevOps & Deployment
- Docker containerization.
- Docker Compose for application and database services.
- Jenkins CI/CD pipeline.
- Automated build and deployment.

## 🛠️ Technologies Used

| Category | Technologies |
|---|---|
| Programming Language | Java 21 |
| Frontend | JSP, HTML, CSS, Bootstrap |
| Backend | Java Servlets, JDBC |
| Database | MySQL |
| ORM / Persistence | JDBC |
| Connection Pool | C3P0 |
| Architecture | MVC Architecture |
| Design Pattern | Front Controller |
| Application Server | Apache Tomcat 11 |
| Logging | Log4j2 |
| Email | Jakarta Mail |
| Reporting | JasperReports |
| Build Tool | Maven |
| Version Control | Git & GitHub |
| API Testing | Postman |
| Containerization | Docker, Docker Compose |
| CI/CD | Jenkins |
| IDE | Eclipse |

## 🏗️ Project Architecture

The project follows MVC architecture with a centralized Front Controller.

```text
                 Client / Browser
                        |
                        v
                   FrontCtl
                (Servlet Filter)
                        |
                        v
                  Controller
                 (BaseCtl)
                        |
                        v
                    Model
                  (BaseModel)
                        |
                        v
                  JDBC Layer
                        |
                        v
                 MySQL Database
                        |
                        v
                    Response
                        |
                        v
                     JSP View
```

### Architecture Components

**1. View Layer**
- JSP pages.
- HTML and Bootstrap.
- Displays application data to users.

**2. Controller Layer**
- Handles HTTP requests.
- Processes user input.
- Calls appropriate business/model methods.
- Controls application navigation.

**3. Model Layer**
- Contains business and database operations.
- Performs CRUD operations.
- Executes SQL queries using JDBC.

**4. Front Controller**
- Centralized request filtering.
- Session validation.
- Authentication checks.
- Controls access to protected resources.

## 📂 Main Project Modules

| Module | Description |
|---|---|
| Student | Manage student information |
| Faculty | Manage faculty records |
| College | Manage college details |
| Course | Manage academic courses |
| Subject | Manage course subjects |
| Marksheet | Manage examination results |
| User | Manage application users |
| Role | Manage user roles |
| Login | User authentication |

## 🗄️ Database Configuration

**Database Name:** `project04`

Configure the database connection in:

`src/main/resources/in/co/rays/proj4/bundle/System.properties`

Example local database configuration:

```properties
driver=com.mysql.cj.jdbc.Driver
url=jdbc:mysql://localhost:3306/project04
username=root
password=YOUR_PASSWORD
```

Replace `YOUR_PASSWORD` with your MySQL password.

## ⚙️ Installation & Setup

### Prerequisites

Make sure the following software is installed:

- JDK 21
- Eclipse IDE
- Apache Tomcat 11
- MySQL Server
- MySQL Workbench
- Maven
- Git

### Step 1: Clone Repository

```bash
git clone https://github.com/nirmal137-nirmal/ORS_Project04.git
```

### Step 2: Open Project in Eclipse

1. Open Eclipse IDE.
2. Select File → Import.
3. Select Existing Projects into Workspace.
4. Browse the cloned project folder.
5. Import the project.

### Step 3: Create Database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE project04;
```

Import the project's database SQL script if available.

### Step 4: Configure Database

Update the database credentials in `System.properties`.

### Step 5: Configure Tomcat

1. Open Eclipse Server tab.
2. Add Apache Tomcat 11.
3. Configure the project with Tomcat.
4. Clean and build the project.

### Step 6: Run Application

Right-click the project:

**Run As → Run on Server**

Open the application:

```text
http://localhost:8080/ORSProject-04
```

## 🐳 Docker Deployment

The project also supports containerized deployment using Docker Compose.

The application uses separate services for:

- Java web application running on Tomcat.
- MySQL database.

Start the application:

```bash
docker compose up -d --build
```

Check running containers:

```bash
docker ps
```

Stop containers:

```bash
docker compose down
```

## 🔄 Jenkins CI/CD Pipeline

Jenkins is used to automate the application build and deployment process.

Pipeline stages:

1. Checkout – Fetch source code from GitHub.
2. Check Tools – Verify Java, Maven and Docker.
3. Build WAR – Compile and package the application.
4. Stop Old Containers – Stop existing deployment.
5. Build and Deploy – Build Docker image and deploy containers.
6. Verify Deployment – Verify application availability.

## 📊 Key Technical Implementations

- Implemented reusable BaseBean, BaseModel, BaseCtl and BaseListCtl classes.
- Used JDBC PreparedStatement for database operations.
- Implemented connection pooling with C3P0.
- Applied transaction management using commit and rollback.
- Implemented centralized exception handling.
- Used Log4j2 for application logging.
- Implemented pagination and search functionality.
- Integrated email and PDF report generation.
- Implemented Docker-based deployment and Jenkins automation.

## 📸 Screenshots

Add your project screenshots here to demonstrate the application.

Suggested screenshots:

- Login Page
- Dashboard
- Student List
- Faculty List
- Course List
- Subject List
- Marksheet List
- Marksheet Report

Example:

```markdown
![Login Page](screenshots/login.png)
![Dashboard](screenshots/dashboard.png)
![Student List](screenshots/student-list.png)
![Marksheet](screenshots/marksheet.png)
```

## 👨‍💻 Developer

**Nirmal Fayake**

Java Full Stack Developer

- GitHub: https://github.com/nirmal137-nirmal
- Project Repository: https://github.com/nirmal137-nirmal/ORS_Project04

## 📄 License

This project is developed for learning and academic purposes.

---

<p align="center">

  **Built with Java ❤️**

</p>
