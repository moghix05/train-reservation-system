# Train Reservation System

A full-stack academic project for managing train journeys, seat reservations and waiting lists. Built with Java, Spring Boot and React, it combines a passenger booking interface with an administration dashboard and automated notifications.

## Features

- Passenger registration and login; train search by departure, destination, date and passenger count.
- Seat booking, reservation history and cancellation.
- FIFO waiting list when capacity is insufficient, with a 10-minute confirmation window when seats become available.
- In-app notifications, with optional email (SMTP) and WhatsApp (Twilio) notifications.
- Administration dashboard for train management, users, reservations and booking statistics.
- Scheduled cleanup of expired reservations and departed trains.

## Technology stack

| Layer | Technologies |
| --- | --- |
| Frontend | React 19, JavaScript, CSS, React Icons, Lottie, Recharts |
| Backend | Java 17, Spring Boot 3.5, Spring MVC, Spring Data JPA, Spring Security, Maven |
| Database | MySQL |
| Integrations | Gmail SMTP, Twilio WhatsApp |

## Architecture

```mermaid
flowchart LR
    UI[React frontend] -->|HTTP / JSON| API[Spring REST controllers]
    API --> SVC[Business services]
    SVC --> REPO[JPA repositories]
    REPO --> DB[(MySQL)]
    SVC --> MSG[Email / WhatsApp]
    JOBS[Scheduled jobs] --> SVC
```

```text
src/main/java/com/trainreservation/
  config/       Spring configuration
  controller/   REST endpoints
  dto/          Request objects
  entity/       Database entities
  repository/   Data access
  service/      Business logic and scheduled tasks
src/main/resources/
train-frontend/
  src/          React components, styles and assets
  public/       Static resources
pom.xml         Maven configuration
```

## Run locally

Prerequisites: JDK 17+, MySQL, Node.js (an LTS release compatible with React Scripts 5), npm.

1. Create a local MySQL database using a test account:

   ```sql
   CREATE DATABASE IF NOT EXISTS train_db;
   ```

2. In PowerShell at the project root, set the local database credentials and start the backend:

   ```powershell
   $env:DB_USERNAME = "your_mysql_user"
   $env:DB_PASSWORD = "your_mysql_password"
   .\mvnw.cmd spring-boot:run
   ```

   On Linux/macOS: set the equivalent environment variables, then use `bash mvnw spring-boot:run`.

3. Open another terminal at the project root and start the frontend:

   ```powershell
   cd train-frontend
   npm ci
   npm start
   ```

4. Open http://localhost:3000. The REST API listens on http://localhost:8080 by default. Create demo users and an administrator, then add future train journeys from the dashboard.

### Environment variables

| Variable | Purpose |
| --- | --- |
| DB_URL | JDBC connection URL (defaults to local train_db) |
| DB_USERNAME, DB_PASSWORD | Local MySQL credentials |
| MAIL_USERNAME, MAIL_PASSWORD | Optional Gmail SMTP credentials (app password) |
| TWILIO_ACCOUNT_SID, TWILIO_AUTH_TOKEN | Optional Twilio credentials |
| TWILIO_FROM_WHATSAPP | Optional WhatsApp sender, including the whatsapp: prefix |

External notifications are skipped if the corresponding credentials are not configured; in-app notifications remain available. Never commit actual credentials.

## REST API overview

| Resource | Purpose |
| --- | --- |
| `/api/auth` | Passenger registration and login |
| `/api/trains` | List and manage journeys |
| `/api/reservations` | Booking, cancellation, waiting list confirmation and rejection |
| `/api/notifications` | User notifications and read status |
| `/api/admin` | Admin account and profile operations |
| `/api/users` | User listing |

## Project status

Educational prototype for local demonstration with synthetic data. The existing API authorization is permissive and does not enforce production-grade authentication or role-based access control. Before any real deployment, implement server-side authorization, validation, transactional reservation concurrency, secure session handling and comprehensive tests. The project must not be exposed publicly as a running service in its current form.

## Project context

Academic project submitted as part of Computer Science and Networks Engineering studies at EMSI Rabat.

## Application Screenshots

### Homepage
![Homepage](screenshots/homepage.jpeg)

### Available trains
![Available trains](screenshots/available-trains.jpeg)

### User registration
![Registration](screenshots/registration.jpeg)

### Administration dashboard
![Admin dashboard](screenshots/admin-dashboard.jpeg)

### Train management
![Train management](screenshots/train-management.jpeg)

### Analytics and statistics
![Analytics](screenshots/analytics.jpeg)

