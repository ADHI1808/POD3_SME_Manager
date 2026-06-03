# SME Manager — Full Stack Project

**Subject Matter Expert Coordination Platform**  
Angular 17 Frontend · Spring Boot 3.2 Backend · H2 (dev) / MySQL (prod)

---

## 📁 Project Structure

```
sme-manager/
├── backend/                    # Spring Boot application
│   ├── pom.xml
│   └── src/main/java/com/smemanager/
│       ├── SmeManagerApplication.java
│       ├── config/
│       │   ├── SecurityConfig.java       # JWT + CORS + RBAC
│       │   └── DataSeeder.java           # Demo data on startup
│       ├── controller/
│       │   ├── AuthController.java       # POST /auth/login, /auth/register
│       │   ├── SmeController.java        # CRUD /admin/smes/**
│       │   ├── CohortRequestController.java  # Admin + POC + SME response endpoints
│       │   └── DashboardController.java  # GET /admin/dashboard, /poc/dashboard
│       ├── dto/                          # All request/response DTOs
│       ├── entity/                       # JPA entities: User, Sme, CohortRequest, SmeResponse, ActivityLog
│       ├── enums/                        # UserRole, AvailabilityStatus, RequestStatus, SmeResponseStatus
│       ├── exception/                    # GlobalExceptionHandler, ResourceNotFoundException
│       ├── repository/                   # Spring Data JPA repositories
│       ├── security/                     # JwtService, JwtAuthFilter
│       └── service/                      # AuthService, SmeService, CohortRequestService, NotificationService, DashboardService, ActivityLogService
│
└── frontend/                   # Angular 17 application
    ├── src/app/
    │   ├── app.module.ts
    │   ├── app-routing.module.ts
    │   ├── core/
    │   │   ├── guards/auth.guard.ts
    │   │   ├── interceptors/jwt.interceptor.ts
    │   │   └── services/
    │   │       ├── auth.service.ts
    │   │       ├── sme.service.ts
    │   │       └── cohort.service.ts
    │   ├── layout/main-layout/           # Sidebar + topbar shell
    │   ├── shared/
    │   │   ├── models/index.ts           # All TypeScript interfaces
    │   │   └── components/
    │   │       ├── status-badge/         # Reusable status badge
    │   │       ├── specialty-chips/      # Colour-coded specialty pills
    │   │       ├── confirm-dialog/       # Reusable confirm modal
    │   │       └── loading-spinner/
    │   └── features/
    │       ├── auth/login/               # Login page with demo buttons
    │       ├── admin/
    │       │   ├── dashboard/            # KPI cards, queue, activity feed
    │       │   ├── sme-database/         # Searchable SME table + Add/Edit modal
    │       │   └── approval/             # Approval list + detail with conflict detection
    │       ├── poc/
    │       │   ├── dashboard/            # POC KPIs + cohort cards
    │       │   ├── cohorts/              # List + Create (2-step wizard)
    │       │   └── tracker/              # Pipeline bar + SME response grid
    │       └── sme/
    │           └── response-portal/      # Public page for Teams ping response
    └── src/environments/
```

---

## 🚀 Quick Start

### Backend (Spring Boot)

```bash
cd backend
./mvnw spring-boot:run
# OR: mvn spring-boot:run

# API base URL: http://localhost:8080/api
# H2 Console:   http://localhost:8080/api/h2-console
```

### Frontend (Angular)

```bash
cd frontend
npm install
ng serve
# App URL: http://localhost:4200
```

---

## 👤 Demo Accounts

| Role  | Email            | Password  | Dashboard          |
|-------|------------------|-----------|--------------------|
| Admin | admin@sme.com    | password  | /admin/dashboard   |
| POC   | priya@sme.com    | password  | /poc/dashboard     |
| POC   | ravi@sme.com     | password  | /poc/dashboard     |

---

## 🔄 Core Workflow

```
POC creates cohort → selects available SMEs → submits to Admin
       ↓
Admin reviews → detects conflicts → Approve & Notify
       ↓
System sends Teams First Ping to each SME (automated)
       ↓
SME clicks Accept/Decline in Teams card or Response Portal
       ↓
SME status → BOOKED (hidden from all future searches)
       ↓
POC tracks responses in Request Tracker → Re-ping / Replace
```

---

## 🌐 API Endpoints

### Auth
```
POST  /api/auth/login         { email, password }
POST  /api/auth/register      { fullName, email, password, role, ... }
```

### Admin — SME Database
```
GET    /api/admin/smes               ?name=&dept=&status=
GET    /api/admin/smes/{id}
POST   /api/admin/smes
PUT    /api/admin/smes/{id}
DELETE /api/admin/smes/{id}
PATCH  /api/admin/smes/{id}/availability   { status }
GET    /api/admin/smes/available           ?specialties=Java,Python
```

### Admin — Approvals
```
GET    /api/admin/requests
GET    /api/admin/requests/pending
GET    /api/admin/requests/{id}
POST   /api/admin/requests/{id}/decision   { decision, adminNote, selectedSmeIds }
POST   /api/admin/requests/{cohortId}/smes/{smeId}/reping
GET    /api/admin/dashboard
```

### POC
```
GET    /api/poc/requests
POST   /api/poc/requests
GET    /api/poc/requests/{id}
GET    /api/poc/dashboard
```

### SME Response (Public — no auth)
```
GET    /api/sme-responses/token/{token}
POST   /api/sme-responses/respond       { token, decision, preferredDate, declineReason }
```

---

## 🏗️ Key Technical Decisions

| Decision | Choice | Reason |
|----------|--------|--------|
| Auth | JWT (stateless) | Scales horizontally; no session store needed |
| DB (dev) | H2 in-memory | Zero config for development |
| DB (prod) | MySQL/PostgreSQL | Swap datasource in application.properties |
| Notifications | Teams webhook + mock mode | `app.teams.notification.enabled=false` by default |
| CORS | Configured for localhost:4200 | Update for production deployment |
| Data seeding | `DataSeeder.java` on startup | Immediately runnable with demo data |

---

## ⚙️ Production Configuration

### Switch to MySQL
```properties
# application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/smedb
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
spring.jpa.hibernate.ddl-auto=update
```

### Enable Teams Notifications
```properties
app.teams.webhook.url=https://outlook.office.com/webhook/your-id
app.teams.notification.enabled=true
```

---

## 📦 Tech Stack

**Backend:**
- Java 21 + Spring Boot 3.2
- Spring Security + JWT (jjwt 0.12.5)
- Spring Data JPA + H2/MySQL
- Lombok + MapStruct
- Apache POI (Excel support)

**Frontend:**
- Angular 17 (standalone-ready)
- Angular Material 17
- RxJS 7.8
- TypeScript 5.4
