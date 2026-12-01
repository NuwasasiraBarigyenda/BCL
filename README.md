# Beitu Connections Limited: website + admin dashboard

Spring Boot 4 (Java 21) + plain HTML/CSS/JS. One app serves both:

- Client website: http://localhost:8080
- Admin dashboard: http://localhost:8080/admin  (login page: /admin/login.html)

## 1. Run
IntelliJ: open `BeituBackendApplication` and press Run. Or in a terminal:
```
cd backend
.\mvnw.cmd spring-boot:run
```
Open http://localhost:8080. Edited a frontend file? Stop, then run again (frontend is copied into the app at build time).
Database: H2 file in `backend/data` (nothing to install). Tables and Beitu content are created automatically by Flyway.

## 2. Admin login (default, CHANGE IMMEDIATELY)
- Username: `admin`
- Password: `ChangeMe-2026!`
Open the Account tab and set a new password (12+ characters). Set your own first admin before going live:
`ADMIN_USERNAME`, `ADMIN_PASSWORD` environment variables (only used when the database has no admin yet).

## 3. Test checklist
1. Home, About, Services, Projects (use the filter), Contact load real Beitu data.
2. Quote page: submit a request, then see it under Admin > Inquiries; set its status to Reviewed.
3. Admin > Services: edit a title, save, refresh the website: it changes immediately.
4. Admin > Projects: add a project with an uploaded image (JPG/PNG/WebP, max 2 MB).
5. Admin > Company & contact: change the phone number; the footer and Contact page update.
6. Enter a wrong password 5 times: the account locks for 15 minutes.
7. `.\mvnw.cmd test` runs the startup test (in-memory H2).

## 4. Use MySQL instead (Phase 2)
Create nothing by hand; set these environment variables in IntelliJ (Run > Edit Configurations > Environment variables):
```
DB_URL=jdbc:mysql://localhost:3306/beitu_db?createDatabaseIfNotExist=true&serverTimezone=Africa/Kampala&allowPublicKeyRetrieval=true&useSSL=false
DB_USERNAME=root
DB_PASSWORD=your-mysql-password
```
## 5. Going live checklist
`APP_PRODUCTION=true` (refuses the default admin password), `COOKIE_SECURE=true` (HTTPS only), a strong `ADMIN_PASSWORD`, and put the site behind HTTPS.

## Security summary
BCrypt (strength 12); ROLE_ADMIN on /api/admin/**; default-deny for other /api paths; 5-failure lockout and per-IP rate limits (login, forms);
HttpOnly + SameSite=Strict session cookie, session-fixation protection, CSRF tokens on all admin and login writes;
Bean Validation on every DTO, JPA only (no SQL concatenation), allow-listed status/category/image fields;
uploads: extension + MIME + magic-byte check, 2 MB limit, random names, stored outside the web root;
CSP, X-Content-Type-Options, X-Frame-Options DENY, Referrer-Policy, Permissions-Policy; CORS closed unless `CORS_ORIGINS` is set;
generic error messages (no stack traces); no secrets in source (dev default only).
