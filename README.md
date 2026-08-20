# LabCare – College Lab System Issue Reporter

LabCare is a complete, focused Java full-stack web application for reporting and resolving college computer-lab issues. It uses server-rendered Thymeleaf pages, a modern responsive interface, secure role-based sessions and a MySQL database.

## Technology

- Java 17 and Spring Boot 3.5
- Spring MVC, Spring Data JPA and Hibernate
- Spring Security with BCrypt (strength 12), CSRF and role authorization
- MySQL 8
- Thymeleaf, HTML5, CSS3 and vanilla JavaScript
- Web3Forms for the public support/contact form
- Maven; H2 is used only during automated tests

## Necessary features

### Student

- Self-register and sign in
- View dashboard totals
- Report an issue by lab, system, category and priority
- Track personal issue history and status
- View profile and security information

### Lab Assistant

- Sign in to a separate role workspace
- View only issues assigned through their lab/admin
- See student, system and issue details
- Change issue status and add a work/resolution note

### Admin

- Monitor all issue totals and recent activity
- Manage issue status and assistant assignment
- Add/enable/disable labs and categories
- Add lab systems
- Create/enable/disable users
- View and print an issue report

### Public

- Modern landing page
- Student registration and shared sign-in
- Support form delivered by Web3Forms

## Project structure

```text
LabCare/
├── database/setup.sql
├── src/main/java/com/labcare/
│   ├── config/          Security and starter data
│   ├── controller/      MVC controllers by role
│   ├── dto/             Validated form objects
│   ├── model/           JPA entities and enums
│   ├── repository/      Spring Data repositories
│   └── service/         Registration, authentication and issue logic
├── src/main/resources/
│   ├── static/          CSS and JavaScript
│   ├── templates/       Thymeleaf frontend
│   └── application.properties
└── src/test/            Context, BCrypt and access-control tests
```

## Software required

1. JDK 17 or a newer JDK capable of building Java 17 source.
2. MySQL Server 8.x. MySQL Workbench is optional but convenient.
3. A browser.

You do **not** need to install Maven separately. `mvnw.cmd` downloads Maven into the project `.mvn` folder the first time it runs. This does not install Maven system-wide.

## Windows setup and run

### 1. Extract the ZIP

Extract it to a simple path, for example:

```text
E:\Desktop\LabCare
```

Open Command Prompt or PowerShell inside that folder.

### 2. Create the database

Open `database/setup.sql` in MySQL Workbench and run it. It creates:

- Database: `labcare_db`
- Local user: `labcare_user`
- Example password: `LabCare@123`

For a real deployment, replace that example password in the SQL file before running it.

### 3. Set environment values in PowerShell

```powershell
$env:LABCARE_DB_USERNAME="labcare_user"
$env:LABCARE_DB_PASSWORD="LabCare@123"
$env:WEB3FORMS_ACCESS_KEY="paste_your_access_key_here"
```

Get the Web3Forms key by creating an access key at [Web3Forms](https://web3forms.com/). The application never stores this key in source control.

If you use CMD instead:

```bat
set LABCARE_DB_USERNAME=labcare_user
set LABCARE_DB_PASSWORD=LabCare@123
set WEB3FORMS_ACCESS_KEY=paste_your_access_key_here
```

### 4. Run tests

```powershell
.\mvnw.cmd clean test
```

Tests use an in-memory H2 database, so MySQL is not required for this command.

### 5. Start the application

```powershell
.\mvnw.cmd spring-boot:run
```

Open [http://localhost:8080](http://localhost:8080).

## Demo accounts

Starter data is inserted only when the users table is empty.

| Role | Email | Password |
|---|---|---|
| Admin | `admin@labcare.edu` | `Admin@123` |
| Lab Assistant | `assistant@labcare.edu` | `Assistant@123` |
| Student | `student@labcare.edu` | `Student@123` |

Change demo passwords before using the application outside a local college demonstration.

## Important configuration

All configuration supports environment variables:

| Variable | Purpose | Default |
|---|---|---|
| `LABCARE_DB_URL` | Complete MySQL JDBC URL | Local `labcare_db` URL |
| `LABCARE_DB_USERNAME` | MySQL username | `root` |
| `LABCARE_DB_PASSWORD` | MySQL password | Empty |
| `WEB3FORMS_ACCESS_KEY` | Web3Forms access key | Empty; send button disabled |
| `PORT` | HTTP port | `8080` |

## Security notes

- Passwords are one-way hashed with BCrypt and never stored as plain text.
- Server-side Spring Security sessions are used; no JWT is needed for this Thymeleaf application.
- CSRF protection remains enabled for every state-changing form.
- Controllers restrict Student, Lab Assistant and Admin URLs by role.
- Assistant issue updates verify that the selected issue is assigned to the signed-in assistant.
- Secrets are loaded from environment variables; `.env` is ignored by Git.

## Build a deployable JAR

```powershell
.\mvnw.cmd clean package
java -jar target\labcare-1.0.0.jar
```

## Common fixes

- **Public Key Retrieval is not allowed:** the included JDBC URL already has `allowPublicKeyRetrieval=true&useSSL=false` for local MySQL development.
- **Access denied for MySQL user:** confirm the three database environment values and rerun `database/setup.sql`.
- **Port 8080 already in use:** set `$env:PORT="8081"` and start again.
- **Web3Forms button disabled:** set `WEB3FORMS_ACCESS_KEY`, stop the server, and restart it.
