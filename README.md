# Local Area Complaint Management System
Local Area Complaint Management System is a REST API for recording and tracking complaints raised by residents of a local area. A resident registers with name, area, street, house number, phone number, and password, then submits a complaint with a title, description, and priority. Each new complaint starts as **PENDING**. An area admin can see complaints that are still open and move a complaint through **PROCESSING**, **COMPLETED**, or **REJECTED**.
Residents can list their own open complaints and their completed complaints. Complaint data is stored in MySQL through Spring Data JPA. Request and response bodies use DTOs, so the API does not expose the JPA entities directly. Swagger UI is included so the endpoints can be tried from the browser.
The project is a backend service. It has no web pages for residents or admins. Clients call the HTTP APIs under `/Resident` and `/Admin`.
## Overview
The system has two roles.
**Resident.** A resident is saved in the `Residents` table. After registration, the resident id is used when a complaint is submitted. The service checks that this resident exists before the complaint is stored. Open complaints are those whose status is not `COMPLETED`. Completed complaints are returned from a separate endpoint. If a list is empty, the API responds with HTTP 404.
**Area admin.** An admin is saved in the `Admin` table. The admin can list complaints that are not completed and can update the status of one complaint by id. The update accepts a JSON body with the new status.
A complaint belongs to one resident. One resident can have many complaints. Status and priority are stored as strings in the database.
| Status | Meaning |
| --- | --- |
| `PENDING` | Default status when a complaint is created |
| `PROCESSING` | Admin has started work on the complaint |
| `COMPLETED` | Complaint is finished |
| `REJECTED` | Complaint was rejected |
| Priority | Meaning |
| --- | --- |
| `HIGH` | Needs attention first |
| `NORMAL` | Standard complaint |
| `LOW` | Can be handled later |
## Features
- Register a resident with area, street number, house number, phone number, and password
- Register an area admin
- Submit a complaint linked to an existing resident
- Set complaint priority to `HIGH`, `NORMAL`, or `LOW`
- Assign `PENDING` automatically when a complaint is saved
- View a resident’s complaints that are not completed
- View a resident’s completed complaints
- View all complaints that are not completed (admin)
- Update a complaint status by complaint id (admin)
- Return HTTP 404 when a complaint list is empty or a complaint id does not exist
- Return HTTP 404 when the resident id on submit does not exist
- Expose interactive API docs with Swagger UI
## Tech stack
| Layer | Technology |
| --- | --- |
| Language | Java 21 |
| Framework | Spring Boot 4.2.1 |
| Web | Spring Web MVC (`spring-boot-starter-webmvc`) |
| Persistence | Spring Data JPA and Hibernate |
| Database | MySQL (`mysql-connector-j`) |
| Boilerplate | Lombok |
| API docs | springdoc OpenAPI 3.2.1 |
| Build | Maven, including the Maven Wrapper (`mvnw`) |
| Tests | Spring Boot test starters for JPA and Web MVC |
## Topics used in this project
- RESTful API design with `@RestController`, `@RequestMapping`, `@GetMapping`, `@PostMapping`, and `@PutMapping`
- Layered architecture: controller, service, repository
- Dependency injection with `@Autowired` and constructor injection (`@RequiredArgsConstructor`)
- Spring Data JPA repositories (`JpaRepository`) and derived query methods
- Entity mapping with `@Entity`, `@Table`, `@Id`, `@GeneratedValue`, and table relationships
- `@ManyToOne` and `@OneToMany` between `Complaint` and `Resident`
- Enums persisted with `@Enumerated(EnumType.STRING)`
- DTO pattern for request and response objects
- Builder pattern with Lombok `@Builder` for entities and DTOs
- Custom runtime exception (`NoDataFoundException`)
- Central exception handling with `@RestControllerAdvice`
- `ResponseEntity` and HTTP status codes (`201 Created`, `200 OK`, `404 Not Found`)
- Bean validation of required columns through JPA `@Column(nullable = false)`
- OpenAPI / Swagger documentation
- External configuration with `application.properties`
## Project structure
```text
LocalAreaComplaintManagementSystem
├── pom.xml
├── mvnw
├── mvnw.cmd
├── HELP.md
└── src
    ├── main
    │   ├── java
    │   │   └── com
    │   │       ├── LocalAreaComplaintManagementSystemApplication.java
    │   │       ├── builder
    │   │       │   ├── ComplaintBuilder.java
    │   │       │   └── ResidentBuilder.java
    │   │       ├── controller
    │   │       │   ├── AdminController.java
    │   │       │   └── ResidentController.java
    │   │       ├── dao
    │   │       │   ├── AdminRepository.java
    │   │       │   ├── ComplaintRepository.java
    │   │       │   └── ResidentRepository.java
    │   │       ├── dto
    │   │       │   ├── ComplaintRequestDTO.java
    │   │       │   ├── ComplaintResponseDTO.java
    │   │       │   ├── ComplaintUpdateRequestDTO.java
    │   │       │   ├── ResidentIdDTO.java
    │   │       │   ├── ResidentRequestDTO.java
    │   │       │   └── ResidentResponseDTO.java
    │   │       ├── entity
    │   │       │   ├── AreaAdmin.java
    │   │       │   ├── Complaint.java
    │   │       │   └── Resident.java
    │   │       ├── enums
    │   │       │   ├── ComplaintEnum.java
    │   │       │   └── ComplaintPriority.java
    │   │       ├── exceptions
    │   │       │   ├── GobalExceptionHandler.java
    │   │       │   └── NoDataFoundException.java
    │   │       ├── service
    │   │       │   ├── ComplaintService.java
    │   │       │   └── ResidentService.java
    │   │       └── serviceImpl
    │   │           ├── AdminService.java
    │   │           ├── ComplaintServiceImpl.java
    │   │           └── ResidentServiceImpl.java
    │   └── resources
    │       └── application.properties
    └── test
        └── java
            └── com
                └── LocalAreaComplaintManagementSystemApplicationTests.java

```
| Package | Responsibility |
| --- | --- |
| `controller` | HTTP endpoints for residents and admins |
| `service` | Service interfaces |
| `serviceImpl` | Business logic for save, search, and status update |
| `dao` | Spring Data JPA repositories |
| `entity` | Database tables: `Residents`, `Complaints`, `Admin` |
| `dto` | JSON request and response models |
| `builder` | Maps DTOs to entities and entities to response DTOs |
| `enums` | Complaint status and priority |
| `exceptions` | Not-found exception and the global handler |
## Database tables
**Residents**
- `residentId` — primary key
- `name` — required and unique
- `area`
- `streetNumber`
- `houseNumber`
- `phoneNumber`
- `password`
**Complaints**
- `complaintId` — primary key
- `title`
- `description`
- `status` — `PENDING`, `PROCESSING`, `COMPLETED`, or `REJECTED`
- `priority` — `HIGH`, `NORMAL`, or `LOW`
- `Resident_Id` — foreign key to the resident who raised the complaint
**Admin**
- `adminId` — primary key
- `adminName` — required and unique
- `password`
Hibernate updates the schema on startup (`spring.jpa.hibernate.ddl-auto=update`). Create the MySQL database before the first run. The configured database name is `localarea`.
## API endpoints
Base URL: `http://localhost:8080`
### Resident
| Method | Path | Description |
| --- | --- | --- |
| `POST` | `/Resident/login` | Register a resident and return the saved profile |
| `POST` | `/Resident/submitComplaint` | Create a complaint for a resident id |
| `GET` | `/Resident/viewComplaint/{id}` | Open complaints for that resident (status is not `COMPLETED`) |
| `GET` | `/Resident/viewComplaintsCompleted/{id}` | Completed complaints for that resident |
Register a resident:
```json
{
  "name": "Ravi Kumar",
  
  "area": "Madhapur",
  "streetNumber": 12,
  "houseNumber": "4B",
  "phoneNumber": 9876543210,
  "password": "resident123"
}
```
Submit a complaint. `residentId` must already exist.
```json
{
  "title": "Street light not working",
  "description": "The light near house 4B has been off for three days.",
  "priority": "HIGH",
  "residentId": 1
}
```
### Admin
| Method | Path | Description |
| --- | --- | --- |
| `POST` | `/Admin/addAdmin` | Save an area admin |
| `GET` | `/Admin/viewAllCompaints` | Complaints whose status is not `COMPLETED` |
| `PUT` | `/Admin/updateComplaint/{complaintId}` | Change the status of one complaint |
Add an admin:
```json
{
  "adminName": "area.admin",
  "password": "admin123"
}
```
Update a complaint:
```json
{
  "status": "PROCESSING"
}
```
Allowed values for `status` are `PENDING`, `PROCESSING`, `COMPLETED`, and `REJECTED`.
## How to run
1. Install **JDK 21**, **Maven** (or use the included wrapper), and **MySQL**.
2. Create the database:
```sql
CREATE DATABASE localarea;
```
3. Set the MySQL username, password, and URL in `src/main/resources/application.properties`. Do not commit a real password to GitHub. Keep credentials only on your machine.
```properties
spring.datasource.username=root
spring.datasource.password=your_password
spring.datasource.url=jdbc:mysql://localhost:3306/localarea
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```
4. Start the application from the project folder:
```bash
./mvnw spring-boot:run
```
On Windows:
```bash
mvnw.cmd spring-boot:run
```
5. Open Swagger UI at [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html).
The server uses port **8080**.
## Suggested flow
1. `POST /Resident/login` and note the returned `residentId`.
2. `POST /Resident/submitComplaint` with that `residentId`. The status is `PENDING`.
3. `GET /Resident/viewComplaint/{id}` to see complaints that are not completed.
4. `POST /Admin/addAdmin` to create an admin.
5. `GET /Admin/viewAllCompaints` to see open complaints.
6. `PUT /Admin/updateComplaint/{complaintId}` with `"status": "COMPLETED"`.
7. `GET /Resident/viewComplaintsCompleted/{id}` to see that resident’s completed complaints.
