# 💼 Job & Internship Application Tracker Backend

![Java](https://img.shields.io/badge/Java-17%2B-orange?style=for-the-badge&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.2-brightgreen?style=for-the-badge&logo=springboot)
![Spring Security](https://img.shields.io/badge/Spring%20Security-JWT-blue?style=for-the-badge&logo=springsecurity)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue?style=for-the-badge&logo=postgresql)
![Docker](https://img.shields.io/badge/Docker-Containers-blue?style=for-the-badge&logo=docker)
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI%203.0-green?style=for-the-badge&logo=swagger)

A production-ready **Job & Internship Application Tracker Backend Application** built with **Spring Boot 3**, **Spring Security (JWT)**, **Spring Data JPA**, **PostgreSQL**, **H2 In-Memory Database**, **Docker**, **Spring Mail**, and **Swagger UI**.

This repository is crafted in a **beginner student-friendly style** with explicit getters, setters, constructors, builders, and detailed **Hinglish comments** throughout the codebase to help students understand, learn, and present Spring Boot backend architecture easily!

---

## 🎯 Key Features

- **User Authentication & Authorization**:
  - Secure Registration & Login endpoints.
  - Stateless **JWT (JSON Web Token)** Bearer authentication.
  - Role-based Access Control (`ROLE_USER`, `ROLE_ADMIN`).
  - BCrypt Password Hashing.

- **Job Application Tracking (CRUD)**:
  - Add, View, Update, and Delete Job/Internship Applications.
  - Tracking fields: Company Name, Job Title, Job Type (`FULL_TIME`, `INTERNSHIP`, `PART_TIME`, `CONTRACT`), Location, Salary/Stipend, Applied Date, Deadline, Interview Date, Notes, and Job Posting Link.
  - Application Lifecycle Status Workflow: `APPLIED` → `OA` (Online Assessment) → `INTERVIEW` → `SELECTED` / `REJECTED`.

- **Multi-Criteria Search, Filtering & Pagination**:
  - Search applications by Company, Job Title, or Location.
  - Filter applications by status (`APPLIED`, `OA`, `INTERVIEW`, `SELECTED`, `REJECTED`).
  - Paginated & Sorted REST API responses (`Pageable`, `Sort`).

- **Resume Attachment Handling**:
  - Upload PDF, DOC, or DOCX resume files for specific applications.
  - Secure local file storage (`./uploads/resumes/`).
  - Download attached resume files via REST API.
  - Delete resume attachments.

- **Dashboard Analytics & Statistics**:
  - Total application metrics.
  - Status breakdown counts (Applied, OA, Interview, Selected, Rejected).
  - Calculated **Response Rate %** & **Selection Rate %**.
  - Upcoming deadlines widget (next 7 days).
  - Recent applications list.

- **Automated Email Reminders**:
  - Scheduled background cron job (`@Scheduled(cron = "0 0 9 * * ?")`) checking application deadlines within 48 hours and sending HTML formatted reminder emails via **Spring Boot Starter Mail**.
  - Test email trigger endpoint.

- **Developer & Deployment Assets**:
  - **Swagger UI** interactive documentation (`/swagger-ui.html`).
  - **H2 Web Console** (`/h2-console`).
  - Multi-stage **Dockerfile** and **docker-compose.yml**.
  - Ready-to-import **Postman Collection** (`Job_Tracker_Postman_Collection.json`).

---

## 📂 Project Architecture

```text
f:\Job & Internship Application Tracker
├── src/main/java/com/tracker/job/
│   ├── JobTrackerApplication.java  # Main Application Entry Point (@EnableScheduling)
│   ├── config/                # SecurityConfig, OpenApiConfig, DataInitializer
│   ├── controller/            # Auth, JobApplication, Dashboard, Reminder Controllers
│   ├── dto/                   # Request & Response DTOs
│   ├── exception/             # Custom Exceptions & GlobalExceptionHandler
│   ├── model/                 # User, JobApplication, Enums (Status, Role, JobType)
│   ├── repository/            # UserRepository, JobApplicationRepository
│   ├── security/              # JwtTokenProvider, JwtAuthenticationFilter, CustomUserDetailsService
│   └── service/               # AuthService, JobApplicationService, DashboardService, EmailReminderService, FileStorageService
├── src/main/resources/
│   ├── application.properties    # PostgreSQL Profile Config
│   └── application-dev.properties# H2 In-Memory DB Profile Config
├── Dockerfile                         # Multi-stage Docker build
├── docker-compose.yml                 # Application + PostgreSQL container orchestration
├── Job_Tracker_Postman_Collection.json # Postman Collection API export
└── pom.xml                            # Maven dependencies configuration
```

---

## 🚀 Getting Started

### Prerequisites
- **Java 17 or higher**
- **Maven** (or use included `./mvnw.cmd` wrapper)
- **Docker & Docker Compose** (Optional, for containerized run)

### Running Locally with H2 Database (Fastest - Zero DB Setup)
```bash
# Clone the repository
git clone https://github.com/krishna3163/Job-And-Internship-Application-Tracker.git
cd Job-And-Internship-Application-Tracker

# Run using Maven Wrapper
.\mvnw.cmd spring-boot:run
```

Once started:
- **Swagger UI Documentation**: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- **H2 Database Console**: [http://localhost:8080/h2-console](http://localhost:8080/h2-console) (JDBC URL: `jdbc:h2:mem:jobtrackerdb`, Username: `sa`, Password: *blank*)

### Running with Docker Compose (PostgreSQL DB + App Container)
```bash
docker-compose up --build
```

---

## 🔑 Default Credentials (Seed Data)

On application startup, demo user and 5 sample applications (Google, Microsoft, Amazon, Flipkart, Adobe) are automatically created:

- **Username**: `demo_student`
- **Email**: `user@example.com`
- **Password**: `password123`

---

## 📡 REST API Endpoints Summary

### 1. Authentication (`/api/v1/auth`)
| Method | Endpoint | Description | Public / Protected |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/v1/auth/register` | Register new user account | Public |
| `POST` | `/api/v1/auth/login` | Login user & receive JWT token | Public |
| `GET` | `/api/v1/auth/me` | Fetch logged-in user profile | Protected (JWT) |

### 2. Job Applications (`/api/v1/applications`)
| Method | Endpoint | Description | Public / Protected |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/v1/applications` | Create new job application | Protected (JWT) |
| `GET` | `/api/v1/applications` | Get paginated applications (with search & filter) | Protected (JWT) |
| `GET` | `/api/v1/applications/{id}` | Get application details by ID | Protected (JWT) |
| `PUT` | `/api/v1/applications/{id}` | Update application details | Protected (JWT) |
| `PATCH` | `/api/v1/applications/{id}/status` | Quick status transition (`APPLIED` → `OA` → `INTERVIEW`) | Protected (JWT) |
| `DELETE` | `/api/v1/applications/{id}` | Delete application | Protected (JWT) |
| `POST` | `/api/v1/applications/{id}/resume` | Upload & attach PDF/DOCX resume | Protected (JWT) |
| `GET` | `/api/v1/applications/{id}/resume` | Download attached resume file | Protected (JWT) |
| `DELETE` | `/api/v1/applications/{id}/resume` | Remove attached resume | Protected (JWT) |

### 3. Dashboard Analytics (`/api/v1/dashboard`)
| Method | Endpoint | Description | Public / Protected |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/v1/dashboard/stats` | Fetch application metrics, status counts & rates | Protected (JWT) |

### 4. Email Reminders (`/api/v1/reminders`)
| Method | Endpoint | Description | Public / Protected |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/v1/reminders/test-email` | Trigger test email to logged-in user | Protected (JWT) |
| `POST` | `/api/v1/reminders/trigger-deadlines-job` | Manually run deadline reminder scan | Protected (JWT) |

---

## 📬 Postman Collection Usage

1. Open Postman and click **Import**.
2. Select `Job_Tracker_Postman_Collection.json` from project root directory.
3. Execute the `Login User` request under **1. Authentication**.
4. The test script will automatically capture and save the Bearer JWT token into `{{jwt_token}}` for all subsequent requests!

---

## 💻 Hinglish Comments Code Style Sample

```java
/**
 * JobApplicationServiceImpl: Job Applications business logic implementation.
 */
@Service
public class JobApplicationServiceImpl implements JobApplicationService {

    // Helper: Application ID verify karna aur Security Ownership Check karna
    private JobApplication getApplicationAndVerifyUser(Long applicationId, User user) {
        JobApplication application = jobApplicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("JobApplication", "id", applicationId));

        // Security Check: Verify that logged-in user owns this job application
        if (!application.getUser().getId().equals(user.getId())) {
            throw new UnauthorizedAccessException("Aap is job application ko access ya modify nahi kar sakte!");
        }

        return application;
    }
}
```

---

## 👨‍💻 Author

- **Krishna Kumar** ([@krishna3163](https://github.com/krishna3163))
