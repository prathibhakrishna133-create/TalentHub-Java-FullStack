# TalentHub — Student Freelancing Marketplace
Dark responsive React frontend + Java 17 Spring Boot backend + MySQL.

## Windows setup
Prerequisites: Java 17 or 21, Maven, Node.js 20+, MySQL Server running. Open two PowerShell terminals in the extracted TalentHub folder.

Backend terminal:
```powershell
cd backend
$env:DB_USER="root"
$env:DB_PASSWORD="YOUR_MYSQL_PASSWORD"
$env:ADMIN_PASSWORD="ChooseYourOwnAdminPassword"
mvn spring-boot:run
```
Use your actual MySQL password locally. If root has no password, use an empty value. The database is created automatically if your account has permission; otherwise run database/schema.sql in MySQL Workbench. Admin creation is optional; login email is admin@talenthub.local and password is the one you chose. Existing admin passwords are not reset on restart.

Frontend terminal:
```powershell
cd frontend
npm install
npm run dev
```
Open http://localhost:5173. Keep both terminals running. Backend uses port 8081. If Vite chooses a different port, free port 5173 or update the backend CORS configuration.

## Demo workflow
1. Register a CLIENT and a STUDENT with different emails and passwords of at least 8 characters.
2. Client posts a project. Log out and sign in as student.
3. Student applies. Client opens Proposals and accepts.
4. Student opens Dashboard and submits work notes or a link.
5. Client opens Dashboard and approves work. Status becomes COMPLETED.
6. Admin can view users, projects and proposals.

## Scope and limitations
This is a local academic MVP, not a production marketplace. Authentication uses random in-memory bearer tokens and BCrypt password hashing, not JWT or Spring Security filter chains. Tokens are lost when backend restarts; log in again. Public project listings currently include project metadata and submission fields in API responses; do not enter confidential work. No real or simulated payment ledger, chat, reviews, notifications, file uploads or deployment configuration are implemented. Admin is read-only. Database relations use ID fields rather than JPA relationship mappings. Build and end-to-end execution have not been verified in the delivery environment. Do not deploy publicly without security hardening and tests.
