<div align="center">

# 🏘️ Local Area Complaint Management System

### A RESTful Backend Application Built with Java & Spring Boot

A backend application designed to help residents report local area complaints and enable area administrators to manage and track complaint resolution.

<br/>

<img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk&logoColor=white"/>
<img src="https://img.shields.io/badge/Spring_Boot-4.2.1-6DB33F?style=for-the-badge&logo=springboot&logoColor=white"/>
<img src="https://img.shields.io/badge/MySQL-Database-4479A1?style=for-the-badge&logo=mysql&logoColor=white"/>
<img src="https://img.shields.io/badge/Hibernate-ORM-59666C?style=for-the-badge&logo=hibernate&logoColor=white"/>
<img src="https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white"/>

<br/><br/>

[Features](#-key-features) •
[Technologies](#-technology-stack) •
[Architecture](#-project-architecture) •
[API Documentation](#-api-endpoints) •
[Installation](#-installation-and-setup)

</div>

---

## 📌 About the Project

The **Local Area Complaint Management System** is a Java-based backend application developed using Spring Boot and MySQL.

It provides a centralized REST API through which residents can register, submit complaints, and track their complaint status.

Area administrators can retrieve pending and ongoing complaints and update their resolution status.

The application follows a layered architecture and uses DTOs to handle API request and response data.

| Project Information | Details |
|:---|:---|
| Project Type | Backend REST API Application |
| Architecture | Layered Architecture |
| Database | MySQL |
| API Documentation | Swagger UI |

---

## 🎯 Key Features

### 👤 Resident Module

- Register residents with personal and address details.
- Submit complaints with title, description, and priority.
- Automatically assign `PENDING` status to new complaints.
- View personal complaints that are not completed.
- View completed complaints separately.
- Associate complaints with existing resident records.

### 🛡️ Area Admin Module

- Register area administrators.
- Retrieve all complaints that are not completed.
- Update complaint status using complaint ID.
- Manage complaint progress through different statuses.

### ⚙️ Backend Features

- RESTful API development using Spring Boot.
- Layered architecture (Controller, Service, Repository).
- Entity relationships using Spring Data JPA.
- DTO-based request and response handling.
- Custom exception handling.
- HTTP response status management.
- Swagger UI integration for API testing.

---

## 🔄 Complaint Workflow

<div align="center">

```text
       👤 RESIDENT REGISTRATION
                  |
                  ▼
          📝 SUBMIT COMPLAINT
                  |
                  ▼
          ⏳ PENDING STATUS
                  |
                  ▼
        🛡️ ADMIN REVIEWS COMPLAINT
                  |
          ┌───────┼────────┐
          ▼       ▼        ▼
      PROCESSING REJECTED COMPLETED
          |                  |
          ▼                  ▼
      ADMIN WORK          RESOLVED
                             |
                             ▼
                   RESIDENT CAN VIEW
                   COMPLETED COMPLAINT
```

</div>

### 📊 Complaint Status

| Status | Description |
|:---|:---|
| 🟡 `PENDING` | Complaint submitted successfully |
| 🔵 `PROCESSING` | Admin has started working on the complaint |
| 🟢 `COMPLETED` | Complaint has been resolved |
| 🔴 `REJECTED` | Complaint has been rejected |

### ⚡ Complaint Priority

| Priority | Description |
|:---|:---|
| 🔴 `HIGH` | Requires immediate attention |
| 🟡 `NORMAL` | Standard priority |
| 🟢 `LOW` | Can be handled later |

---

## 🛠️ Technology Stack

<div align="center">

| Technology | Purpose |
|:---:|:---|
| <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/java/java-original.svg" width="35"/> **Java 21** | Programming Language |
| <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/spring/spring-original.svg" width="35"/> **Spring Boot** | Backend Framework |
| <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/mysql/mysql-original.svg" width="35"/> **MySQL** | Relational Database |
| <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/hibernate/hibernate-original.svg" width="35"/> **Hibernate** | ORM Framework |
| <img src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/maven/maven-original.svg" width="35"/> **Maven** | Build Management |
| **Spring Data JPA** | Database Operations |
| **Lombok** | Boilerplate Reduction |
| **Swagger / OpenAPI** | API Documentation |
| **Postman** | API Testing |

</div>

---

## 🏗️ Project Architecture

The application follows a layered architecture to separate responsibilities and maintain code organization.

```text
                  CLIENT
                    |
                    ▼
             CONTROLLER LAYER
                    |
                    ▼
              SERVICE LAYER
                    |
                    ▼
             REPOSITORY LAYER
                    |
                    ▼
               MYSQL DATABASE
```

### 📂 Project Structure

```text
LocalAreaComplaintManagementSystem
│
├── src
│   │
│   ├── main
│   │   │
│   │   ├── java
│   │   │   │
│   │   │   └── com
│   │   │       │
│   │   │       ├── builder
│   │   │       │   ├── ComplaintBuilder.java
│   │   │       │   └── ResidentBuilder.java
│   │   │       │
│   │   │       ├── controller
│   │   │       │   ├── AdminController.java
│   │   │       │   └── ResidentController.java
│   │   │       │
│   │   │       ├── dao
│   │   │       │   ├── AdminRepository.java
│   │   │       │   ├── ComplaintRepository.java
│   │   │       │   └── ResidentRepository.java
│   │   │       │
│   │   │       ├── dto
│   │   │       │   ├── ComplaintRequestDTO.java
│   │   │       │   ├── ComplaintResponseDTO.java
│   │   │       │   ├── ComplaintUpdateRequestDTO.java
│   │   │       │   ├── ResidentIdDTO.java
│   │   │       │   ├── ResidentRequestDTO.java
│   │   │       │   └── ResidentResponseDTO.java
│   │   │       │
│   │   │       ├── entity
│   │   │       │   ├── AreaAdmin.java
│   │   │       │   ├── Complaint.java
│   │   │       │   └── Resident.java
│   │   │       │
│   │   │       ├── enums
│   │   │       │   ├── ComplaintEnum.java
│   │   │       │   └── ComplaintPriority.java
│   │   │       │
│   │   │       ├── exceptions
│   │   │       │   ├── GobalExceptionHandler.java
│   │   │       │   └── NoDataFoundException.java
│   │   │       │
│   │   │       ├── service
│   │   │       │   ├── ComplaintService.java
│   │   │       │   └── ResidentService.java
│   │   │       │
│   │   │       └── serviceImpl
│   │   │           ├── AdminService.java
│   │   │           ├── ComplaintServiceImpl.java
│   │   │           └── ResidentServiceImpl.java
│   │   │
│   │   └── resources
│   │       └── application.properties
│   │
│   └── test
│       └── java
│           └── com
│               └── LocalAreaComplaintManagementSystemApplicationTests.java
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

### 📦 Package Responsibilities

| Package | Responsibility |
|:---|:---|
| `controller` | Handles HTTP requests |
| `service` | Defines service interfaces |
| `serviceImpl` | Implements business logic |
| `dao` | Database operations using JPA |
| `entity` | Database entity classes |
| `dto` | Request and response objects |
| `builder` | Entity and DTO conversion |
| `enums` | Complaint status and priority |
| `exceptions` | Custom exception handling |

---

## 🗄️ Database Design

The application uses MySQL with three main tables.

### 1️⃣ Residents

| Column | Description |
|:---|:---|
| `residentId` | Primary Key |
| `name` | Resident Name |
| `area` | Area Name |
| `streetNumber` | Street Number |
| `houseNumber` | House Number |
| `phoneNumber` | Contact Number |
| `password` | Password |

### 2️⃣ Complaints

| Column | Description |
|:---|:---|
| `complaintId` | Primary Key |
| `title` | Complaint Title |
| `description` | Complaint Details |
| `status` | Complaint Status |
| `priority` | Complaint Priority |
| `Resident_Id` | Foreign Key |

### 3️⃣ Admin

| Column | Description |
|:---|:---|
| `adminId` | Primary Key |
| `adminName` | Admin Name |
| `password` | Password |

### 🔗 Entity Relationship

```text
       RESIDENT
           |
           | 1
           |
           | Many
           |
       COMPLAINT

         ADMIN
           |
           └── Manages complaint status
```

**Relationship:** One Resident can submit multiple Complaints. Each Complaint belongs to one Resident.

---

## 🌐 API Endpoints

**Base URL:**

```http
http://localhost:8080
```

### 👤 Resident APIs

| HTTP Method | Endpoint | Description |
|:---:|:---|:---|
| 🟢 POST | `/Resident/login` | Register a resident |
| 🟢 POST | `/Resident/submitComplaint` | Submit a complaint |
| 🔵 GET | `/Resident/viewComplaint/{id}` | View open complaints |
| 🔵 GET | `/Resident/viewComplaintsCompleted/{id}` | View completed complaints |

### 🛡️ Admin APIs

| HTTP Method | Endpoint | Description |
|:---:|:---|:---|
| 🟢 POST | `/Admin/addAdmin` | Register an admin |
| 🔵 GET | `/Admin/viewAllCompaints` | View open complaints |
| 🟠 PUT | `/Admin/updateComplaint/{complaintId}` | Update complaint status |

---

## 🧪 API Request Examples

### 1️⃣ Register Resident

<img src="https://img.shields.io/badge/POST-Register_Resident-49cc90?style=for-the-badge&logo=postman&logoColor=white"/>

**Endpoint:**

```http
POST /Resident/login
```

**Request Body:**

```json
{
  "name": "Ravi Kumar",
  "area": "Madhapur",
  "streetNumber": 12,
  "houseNumber": "4B",
  "phoneNumber": 9876543210,
  "password": "your_password"
}
```

---

### 2️⃣ Submit Complaint

<img src="https://img.shields.io/badge/POST-Submit_Complaint-49cc90?style=for-the-badge&logo=postman&logoColor=white"/>

**Endpoint:**

```http
POST /Resident/submitComplaint
```

**Request Body:**

```json
{
  "title": "Street light not working",
  "description": "The street light near house 4B is not working.",
  "priority": "HIGH",
  "residentId": 1
}
```

---

### 3️⃣ Register Admin

<img src="https://img.shields.io/badge/POST-Register_Admin-49cc90?style=for-the-badge&logo=postman&logoColor=white"/>

**Endpoint:**

```http
POST /Admin/addAdmin
```

**Request Body:**

```json
{
  "adminName": "area.admin",
  "password": "your_password"
}
```

---

### 4️⃣ Update Complaint Status

<img src="https://img.shields.io/badge/PUT-Update_Status-orange?style=for-the-badge&logo=postman&logoColor=white"/>

**Endpoint:**

```http
PUT /Admin/updateComplaint/{complaintId}
```

**Request Body:**

```json
{
  "status": "PROCESSING"
}
```

### 📊 Allowed Complaint Status Values

| Status | Description |
|:---|:---|
| 🟡 `PENDING` | Newly submitted complaint |
| 🔵 `PROCESSING` | Complaint is being handled |
| 🟢 `COMPLETED` | Complaint resolved |
| 🔴 `REJECTED` | Complaint rejected |

**Note:** Replace `{complaintId}` with the actual complaint ID when updating a complaint.

---

## ⚙️ Installation and Setup

### 📋 Prerequisites

Make sure you have installed:

- ☕ JDK 21
- 🗄️ MySQL Server
- 🔧 Maven (optional if using Maven Wrapper)
- 💻 IntelliJ IDEA / Eclipse / VS Code
- 🌐 Postman or Swagger UI

### Step 1: Clone Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### Step 2: Navigate to Project

```bash
cd LocalAreaComplaintManagementSystem
```

### Step 3: Create MySQL Database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE localarea;
```

### Step 4: Configure Database

Open:

`src/main/resources/application.properties`

Configure your database credentials:

```properties
spring.datasource.username=root
spring.datasource.password=your_password
spring.datasource.url=jdbc:mysql://localhost:3306/localarea

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

**Important:** Never upload your actual database password to GitHub.

### Step 5: Run Application

**Windows:**

```bash
mvnw.cmd spring-boot:run
```

**Linux / macOS:**

```bash
./mvnw spring-boot:run
```

### Step 6: Open Swagger UI

After successfully starting the application, open:

```text
http://localhost:8080/swagger-ui/index.html
```

You can now explore and test the available REST APIs.

---

## 🧠 Concepts Implemented

This project helped implement and understand the following backend development concepts:

- Java Object-Oriented Programming.
- Spring Boot REST API development.
- Spring MVC and REST Controllers.
- Dependency Injection.
- Layered Architecture.
- Spring Data JPA.
- Hibernate ORM.
- One-to-Many and Many-to-One Relationships.
- DTO Design Pattern.
- Builder Pattern.
- Enum Mapping.
- Custom Exceptions.
- Global Exception Handling.
- HTTP Methods and Status Codes.
- MySQL Database Integration.
- Swagger API Documentation.
- Maven Dependency Management.

---

## 🚀 Future Enhancements

Potential improvements for future versions:

- Spring Security integration.
- Role-based authorization.
- Password encryption.
- JWT authentication.
- Complaint image attachments.
- Email notifications.
- Admin dashboard.
- Complaint analytics and reports.

---

## 👨‍💻 Developer

<div align="center">

### Dikshith Chary

**Java Backend Developer | B.Tech CSE Student**

Interested in Java, Spring Boot, REST APIs and Backend Development.

<br/>

<a href="https://github.com/katakamdikshith">
<img src="https://img.shields.io/badge/GitHub-Profile-181717?style=for-the-badge&logo=github&logoColor=white"/>
</a>

</div>

---

<div align="center">

### ⭐ If you find this project interesting, consider giving it a star!

**Built with Java & Spring Boot ❤️**

</div>
