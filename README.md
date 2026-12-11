🩺 Amrutam Telemedicine Platform
A production-oriented Telemedicine Backend Platform developed using Java, Spring Boot, Spring Security, JWT Authentication, PostgreSQL, and Docker.

The platform enables secure healthcare workflows including doctor management, availability scheduling, appointment booking, consultations, prescription management, audit logging, and analytics.

🚀 Features
Authentication & Security
User Registration and Login
JWT Authentication & Authorization
BCrypt Password Encryption
Spring Security Integration
Role-Based Access Control (Admin, Doctor, Patient)
Doctor Management
Create and Manage Doctors
View Doctor Profiles
Specialization and Experience Tracking
Availability Management
Create Doctor Availability Slots
View Doctor Availability
Duplicate Slot Prevention
Appointment Booking
Book Appointments
View Patient Appointments
Double Booking Prevention
Consultation Management
Create Consultations
Diagnosis Tracking
Doctor Notes Management
Prescription Management
Create Prescriptions
Medication and Dosage Tracking
Audit Logging
Track Business Activities
Appointment Booking Logs
Consultation Logs
Prescription Logs
Analytics
Total Doctors
Total Patients
Total Appointments
Total Consultations
Total Prescriptions
API Documentation
Swagger/OpenAPI Integration
Deployment
Dockerized Backend Application
🛠️ Tech Stack
Backend
Java 21
Spring Boot
Spring Security
JWT
Hibernate / JPA
Database
PostgreSQL
Documentation
Swagger / OpenAPI
Build Tool
Maven
Containerization
Docker
Version Control
Git
GitHub
📁 Project Structure
src/main/java/com/sreenibha/telemedicine

├── auth ├── user ├── doctor ├── availability ├── appointment ├── consultation ├── prescription ├── audit ├── analytics ├── exception └── config

🔗 Core Workflow
Patient ↓ Login/Register ↓ Search Doctor ↓ View Availability Slots ↓ Book Appointment ↓ Consultation ↓ Prescription

🔐 Authentication Flow
Login ↓ Validate Credentials ↓ Generate JWT Token ↓ Authorize Requests ↓ Access Protected APIs

📚 API Modules
Authentication
POST /api/auth/login
POST /api/users/register
Doctors
POST /api/doctors
GET /api/doctors
GET /api/doctors/{id}
Availability
POST /api/availability
GET /api/availability/{doctorId}
Appointments
POST /api/appointments
GET /api/appointments/patient/{patientId}
Consultations
POST /api/consultations
Prescriptions
POST /api/prescriptions
Audit Logs
GET /api/audit
Analytics
GET /api/admin/analytics
📖 Swagger Documentation
After starting the application:

http://localhost:8081/swagger-ui/index.html

🐳 Run Using Docker
Build Image
docker build -t telemedicine-app .

Run Container
docker run -p 8081:8081 telemedicine-app

💻 Run Locally
Build Project
./mvnw clean package

Start Application
java -jar target/telemedicine-backend-0.0.1-SNAPSHOT.jar

🎯 Key Implementations
JWT Authentication
BCrypt Password Encoding
Global Exception Handling
Dockerized Deployment
Audit Logging
Analytics APIs
Duplicate Slot Prevention
Double Booking Prevention
Swagger Documentation
👨‍💻 Author
Sreenibha Morla

LinkedIn: https://linkedin.com/in/sreenibha-morla-99b83120a

Email: msreenibha@gmail.com
