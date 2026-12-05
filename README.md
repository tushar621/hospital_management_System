# Hospital Management System (Spring Boot REST API)

A backend REST API built with **Java and Spring Boot** to manage **patients, doctors, and appointments**. It follows a layered architecture (controller, service, repository), uses DTOs with request validation, and returns clear error responses through a global exception handler. All endpoints were tested with Postman.

## Features

- Patient management: create, view, update, and delete patients
- Doctor management: create, view, update, and delete doctors
- Appointment booking, rescheduling, cancelling, and completing
- Filter appointments by status, patient, or doctor
- Request validation using Jakarta Bean Validation (`@Valid`)
- Centralized error handling with custom exceptions (not found, duplicate resource, bad request)
- DTO layer to keep API models separate from database entities

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java |
| Framework | Spring Boot, Spring Web, Spring Data JPA |
| Database | MySQL (SQL) |
| Validation | Jakarta Bean Validation |
| Build tool | Maven |
| API testing | Postman |

## Project Structure

```
src/main/java/com/hospital_management
├── controller   # REST controllers (Patient, Doctor, Appointment)
├── dto          # Request/response objects and ApiError
├── entity       # JPA entities and enums (Patient, Doctor, Appointment, Gender, AppointmentStatus)
├── exception    # Custom exceptions and GlobalExceptionHandler
├── repository   # Spring Data JPA repositories
├── service      # Business logic
└── HospitalManagementApplication.java
```

## API Endpoints

### Appointments (`/api/appointments`)

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/appointments` | Book a new appointment |
| GET | `/api/appointments` | Get all appointments (optional `?status=`) |
| GET | `/api/appointments/{id}` | Get an appointment by ID |
| GET | `/api/appointments/patient/{patientId}` | Get appointments of a patient |
| GET | `/api/appointments/doctor/{doctorId}` | Get appointments of a doctor |
| PUT | `/api/appointments/{id}` | Reschedule an appointment |
| PATCH | `/api/appointments/{id}/cancel` | Cancel an appointment |
| PATCH | `/api/appointments/{id}/complete` | Mark an appointment as completed |
| DELETE | `/api/appointments/{id}` | Delete an appointment |

### Patients (`/api/patients`)

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/patients` | Register a patient |
| GET | `/api/patients` | Get all patients |
| GET | `/api/patients/{id}` | Get a patient by ID |
| PUT | `/api/patients/{id}` | Update a patient |
| DELETE | `/api/patients/{id}` | Delete a patient |

### Doctors (`/api/doctors`)

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/doctors` | Add a doctor |
| GET | `/api/doctors` | Get all doctors |
| GET | `/api/doctors/{id}` | Get a doctor by ID |
| PUT | `/api/doctors/{id}` | Update a doctor |
| DELETE | `/api/doctors/{id}` | Delete a doctor |

## Getting Started

### Prerequisites

- Java 17 or later
- Maven 3.8+
- MySQL 8+
- Postman (optional, for testing the APIs)

### Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/tushar621/hospital_management_System.git
   cd hospital_management_System
   ```

2. **Create the database**
   ```sql
   CREATE DATABASE hospital_management;
   ```

3. **Configure the database connection** in `src/main/resources/application.properties`
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/hospital_management
   spring.datasource.username=YOUR_DB_USERNAME
   spring.datasource.password=YOUR_DB_PASSWORD
   spring.jpa.hibernate.ddl-auto=update
   ```

4. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

5. The API runs at `http://localhost:8080`.

## Testing the APIs with Postman

1. Start the application.
2. Import the Postman collection from the `postman/` folder, or create the requests manually using the endpoints above.
3. Create a doctor and a patient first, then book an appointment using their IDs.

**Sample request: book an appointment**

`POST /api/appointments`

```json
{
  "patientId": 1,
  "doctorId": 1,
  "appointmentDateTime": "2026-12-10T10:30:00",
  "reason": "General checkup"
}
```

Adjust the field names to match your `AppointmentRequest` class.

**Sample error response**

```json
{
  "status": 404,
  "message": "Appointment not found with id 99"
}
```

## Screenshots

## Screenshots

### Appointments API
<img width="1680" alt="Appointments API" src="https://github.com/user-attachments/assets/625417e3-fdf5-4899-8a97-778d2c8c49e9" />

### Patient API
<img width="1680" alt="Patient API" src="https://github.com/user-attachments/assets/050acd81-9cc0-4011-adca-640e7c7109e0" />

### Error handling (409 Conflict)
<img width="1680" height="1050" alt="Screenshot 2026-12-05 at 20 36 51" src="https://github.com/user-attachments/assets/6cae3b8d-f45c-493d-9084-f8136c2bcace" />


### Postman testing
<img width="1680" alt="Postman API testing" src="https://github.com/user-attachments/assets/a8eaac9e-c94a-4264-8921-32baef14bc9d" />

## What I Learned

- Designing a layered Spring Boot application
- Building REST APIs with proper HTTP methods and status codes (201, 204, 404, 409)
- Request validation and centralized exception handling
- Modeling relationships between entities with JPA
- Testing APIs with Postman

## Future Improvements

- JWT authentication and role-based access (admin, doctor, patient)
- Swagger/OpenAPI documentation
- Pagination and sorting
- Unit and integration tests with JUnit and Mockito
- Docker support

## Author

**Tushar Bokade**
Java Backend Developer, Nagpur, India
[GitHub](https://github.com/tushar621) | [LinkedIn](https://www.linkedin.com/in/tushar-bokade-1246a3339)
