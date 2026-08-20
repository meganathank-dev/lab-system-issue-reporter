# LabCare – Lab System Issue Reporter

[![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.6-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.x-4479A1?style=for-the-badge&logo=mysql&logoColor=white)](https://www.mysql.com/)
[![Maven](https://img.shields.io/badge/Maven-3.9-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![Render](https://img.shields.io/badge/Deployed%20on-Render-46E3B7?style=for-the-badge&logo=render&logoColor=black)](https://render.com/)

LabCare is a full-stack Java web application for reporting, assigning, tracking, and resolving issues in college computer laboratories. It provides separate, role-based workflows for students, lab assistants, and administrators through a responsive Thymeleaf interface backed by Spring Boot and MySQL.

**Live application:** [https://lab-system-issue-reporter.onrender.com](https://lab-system-issue-reporter.onrender.com)

> The live application uses Render's free web-service tier. If it has been inactive, the first request can take approximately one minute while the service starts.

## Table of contents

- [Project objective](#project-objective)
- [Features](#features)
- [User roles](#user-roles)
- [Technology stack](#technology-stack)
- [Application architecture](#application-architecture)
- [Database model](#database-model)
- [Security](#security)
- [Getting started](#getting-started)
- [Configuration](#configuration)
- [Running tests](#running-tests)
- [Deployment](#deployment)
- [Web3Forms integration](#web3forms-integration)
- [Troubleshooting](#troubleshooting)
- [Author](#author)

## Project objective

Computer-lab issues are often communicated verbally or through unstructured messages, making them difficult to track and resolve. LabCare provides one accountable workflow where:

1. A student reports a problem with the relevant lab, system, category, priority, and description.
2. A lab assistant reviews and works on the issue.
3. The issue status is updated as work progresses.
4. Administrators manage the supporting master data, users, issues, and reports.
5. Students can follow the current state of their submitted issues.

The project intentionally focuses on the features required for a college mini project without adding unnecessary enterprise complexity.

## Features

### Public

- Modern responsive landing page
- Application overview and workflow information
- Student registration
- Secure sign-in
- Contact page
- Loading and submission feedback for interactive forms and buttons

### Student

- Create a student account
- Sign in and sign out
- View a personalized dashboard
- Submit a new laboratory issue
- Select the affected lab, system, and issue category
- Set issue priority and provide a detailed description
- View and track submitted issues
- Review current status and resolution progress
- View and update profile information

### Lab assistant

- Secure role-based sign-in
- View assistant dashboard
- Review available or assigned issues
- Open complete issue details
- Update issue progress and status
- Add resolution-related information

### Administrator

- Secure administrator dashboard
- View issue and system summaries
- Manage all reported issues
- Manage laboratories
- Manage lab systems/assets
- Manage issue categories
- Manage users and roles
- View reports and operational summaries

## User roles

| Role | Main responsibility | Account creation |
|---|---|---|
| Student | Report and track laboratory issues | Self-registration |
| Lab assistant | Review issues and update resolution progress | Managed by administrator/initial data configuration |
| Administrator | Manage issues, labs, systems, categories, users, and reports | Initial data configuration |

Initial administrative accounts are created by `DataInitializer.java`. Review and change all demonstration credentials before using the application outside a local or academic demonstration environment.

## Technology stack

### Backend

- Java 17
- Spring Boot 3.5.6
- Spring MVC
- Spring Data JPA
- Hibernate ORM
- Spring Security
- BCrypt password hashing
- Jakarta Bean Validation
- Maven

### Frontend

- HTML5
- CSS3
- JavaScript
- Thymeleaf
- Responsive server-rendered templates

### Database and testing

- MySQL 8.x for development and deployment
- H2 in-memory database for automated tests
- JUnit and Spring Boot Test
- Spring Security Test

### Deployment

- GitHub for source control
- Docker multi-stage build
- Render Free Web Service
- Aiven Free MySQL

## Application architecture

The project uses a conventional layered Spring Boot architecture:

```text
Browser
   |
   v
Spring MVC Controllers
   |
   v
Service Layer
   |
   v
Spring Data JPA Repositories
   |
   v
MySQL Database
```

### Project structure

```text
LabCare/
├── database/
│   └── setup.sql
├── src/
│   ├── main/
│   │   ├── java/com/labcare/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── model/
│   │   │   ├── repository/
│   │   │   └── service/
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/
│   │       │   └── js/
│   │       ├── templates/
│   │       │   ├── admin/
│   │       │   ├── assistant/
│   │       │   ├── auth/
│   │       │   ├── fragments/
│   │       │   └── student/
│   │       └── application.properties
│   └── test/
├── .env.example
├── .gitignore
├── Dockerfile
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Database model

The main application entities are:

| Entity | Purpose |
|---|---|
| `User` | Stores user identity, BCrypt password hash, profile data, and role |
| `Lab` | Represents a college computer laboratory |
| `SystemAsset` | Represents a system/equipment item belonging to a lab |
| `Category` | Classifies issues such as hardware, software, network, or peripherals |
| `Issue` | Stores the reported problem, priority, status, ownership, and resolution data |

Hibernate manages the application tables using:

```properties
spring.jpa.hibernate.ddl-auto=update
```

The database itself must exist and be accessible; tables are created or updated automatically when the application starts.

## Security

- Authentication is implemented with Spring Security.
- Authorization is role-based for students, assistants, and administrators.
- Passwords are stored as BCrypt hashes and are never stored as plain text.
- Database passwords and API keys are supplied through environment variables.
- Secrets are excluded from Git through `.gitignore`.
- Server-side validation is used for submitted form data.

Never commit real credentials to `application.properties`, `.env.example`, SQL files, or Git history.

## Getting started

### Prerequisites

Install the following software:

- JDK 17 or a newer JDK capable of compiling Java 17 source
- MySQL Server 8.x
- MySQL Workbench (optional, but recommended)
- Git

You do not need to install Maven separately because the repository includes Maven Wrapper scripts.

### 1. Clone the repository

```bash
git clone https://github.com/meganathank-dev/lab-system-issue-reporter.git
cd lab-system-issue-reporter
```

### 2. Create the MySQL database

Open `database/setup.sql` in MySQL Workbench. Before running it, replace the placeholder password with a strong local password.

The script creates:

- Database: `labcare_db`
- Local database user: `labcare_user`
- Required privileges for the application database

Execute the complete script using a MySQL administrative account.

### 3. Configure environment variables

#### Windows PowerShell — current terminal session

```powershell
$env:LABCARE_DB_URL="jdbc:mysql://localhost:3306/labcare_db?createDatabaseIfNotExist=true&allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=Asia/Kolkata"
$env:LABCARE_DB_USERNAME="labcare_user"
$env:LABCARE_DB_PASSWORD="your_local_mysql_password"
```

These session variables are removed when the PowerShell window is closed. Set them again in a new terminal or store them as Windows user environment variables.

#### Linux/macOS

```bash
export LABCARE_DB_URL='jdbc:mysql://localhost:3306/labcare_db?createDatabaseIfNotExist=true&allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=Asia/Kolkata'
export LABCARE_DB_USERNAME='labcare_user'
export LABCARE_DB_PASSWORD='your_local_mysql_password'
```

### 4. Run the application

#### Windows

```powershell
.\mvnw.cmd spring-boot:run
```

#### Linux/macOS

```bash
chmod +x mvnw
./mvnw spring-boot:run
```

Open the application at:

```text
http://localhost:8080
```

Stop the application with `Ctrl + C`.

## Configuration

The application reads configuration from `src/main/resources/application.properties` and supports the following environment variables:

| Variable | Required | Description | Local default |
|---|---|---|---|
| `PORT` | No | HTTP port assigned by the hosting platform | `8080` |
| `LABCARE_DB_URL` | Recommended | Complete MySQL JDBC connection URL | Local `labcare_db` URL |
| `LABCARE_DB_USERNAME` | Recommended | MySQL username | `root` |
| `LABCARE_DB_PASSWORD` | Recommended | MySQL password | Empty |
| `WEB3FORMS_ACCESS_KEY` | No | Optional Web3Forms contact-email access key | Empty/disabled |

Use `.env.example` only as a reference. Spring Boot does not automatically load it as a dotenv file.

## Running tests

The test configuration uses an H2 in-memory database, so tests do not modify the local MySQL database.

#### Windows

```powershell
.\mvnw.cmd clean test
```

#### Linux/macOS

```bash
./mvnw clean test
```

A successful run ends with:

```text
BUILD SUCCESS
```

## Deployment

The current production-style demonstration uses Render for the web application and Aiven for MySQL.

### Render Web Service

The repository includes a multi-stage `Dockerfile` that:

1. Builds the project with Maven and Java 17.
2. Skips automated tests during the container build.
3. Copies only the packaged application into the runtime image.
4. Starts Spring Boot with memory settings suitable for Render's free instance.

Create a Render Web Service with these settings:

| Setting | Value |
|---|---|
| Runtime | Docker |
| Branch | `main` |
| Region | Singapore |
| Root directory | Empty (repository root) |
| Instance type | Free |

Add the following secret environment variables in Render:

```text
LABCARE_DB_URL=jdbc:mysql://YOUR_AIVEN_HOST:YOUR_AIVEN_PORT/defaultdb?sslMode=REQUIRED&serverTimezone=UTC
LABCARE_DB_USERNAME=avnadmin
LABCARE_DB_PASSWORD=YOUR_AIVEN_PASSWORD
```

Do not manually define `PORT` on Render. Render supplies it automatically, and the application reads it through `${PORT:8080}`.

### Aiven MySQL

Create an Aiven for MySQL service on the Free tier and use the connection information from its Overview page:

- Host
- Port
- Database name (`defaultdb` by default)
- Username (`avnadmin` by default)
- Password

Use an SSL-enabled JDBC URL when connecting from Render. Do not paste Aiven credentials into source files or GitHub.

### Free-tier behaviour

- Render free web services spin down after inactivity.
- The first request after inactivity can take approximately one minute.
- Aiven free services are suitable for learning, demonstrations, and small academic workloads.
- Free tiers have limited CPU, memory, storage, and connection capacity and should not be treated as production infrastructure.

## Web3Forms integration

The project supports an optional Web3Forms contact-email integration through:

```text
WEB3FORMS_ACCESS_KEY
```

This key is not configured in the current free deployment. The main issue-reporting application works without it, but contact-email delivery remains disabled until a valid access key is added to the hosting environment.

## Troubleshooting

### `Access denied for user 'root'@'localhost'`

The application did not receive the intended database environment variables. Set `LABCARE_DB_USERNAME`, `LABCARE_DB_PASSWORD`, and `LABCARE_DB_URL` in the same terminal session before starting Spring Boot.

### Environment variables disappear after reopening PowerShell

Variables assigned with `$env:...` apply only to the current process. Define them again or save them as Windows user environment variables, then open a new terminal.

### `Public Key Retrieval is not allowed`

For the local MySQL connection, ensure that the JDBC URL contains:

```text
allowPublicKeyRetrieval=true&useSSL=false
```

Do not use this non-SSL local configuration for the hosted Aiven database. Use `sslMode=REQUIRED` for Aiven.

### Application takes time to open on Render

This is expected after the free service has been inactive. Wait approximately one minute and refresh once.

### Port already in use locally

Stop the other service using port `8080`, or temporarily set another port:

```powershell
$env:PORT="8081"
.\mvnw.cmd spring-boot:run
```

### Docker deployment cannot connect to Aiven

Verify all three Render database variables, confirm that the Aiven service status is `Running`, and ensure the JDBC URL uses the Aiven host, port, `defaultdb`, and `sslMode=REQUIRED`.

## Academic scope

LabCare was developed as a college Java full-stack web development project. It demonstrates requirement analysis, role-based authentication, CRUD operations, relational database design, responsive UI development, validation, testing, Git-based collaboration, and cloud deployment.

## Author

**Meganathan K**  
B.E. Computer Science and Engineering  
The Kavery Engineering College  
Batch 2023–2027

- GitHub: [meganathank-dev](https://github.com/meganathank-dev)
- Repository: [lab-system-issue-reporter](https://github.com/meganathank-dev/lab-system-issue-reporter)

---

If this project is useful for learning or academic reference, consider starring the repository.
