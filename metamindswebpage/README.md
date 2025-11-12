# Metaminds Backend (Spring Boot)

## What is included
- Spring Boot 3 REST API
- Spring Security + JWT authentication
- MySQL (configure in application.properties)
- Entities: User, Role, Service, ClientLogo, ContactMessage
- Controllers for basic CRUD and auth
- File upload (local) support for client logos and portfolio (simple)

## Setup in IntelliJ
1. Install JDK 17.
2. Open IntelliJ -> File -> New -> Project from Existing Sources -> select `pom.xml`.
3. Wait for Maven to import dependencies.
4. Configure Run Configuration: main class `com.metaminds.MetamindsApplication`.
5. Create MySQL database `metamindsdb` and update `src/main/resources/application.properties` with credentials.
6. Run the app.

## Default admin
You can create users via API `/api/auth/register` or implement a data initializer.

