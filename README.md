📦 Spring Boot CRUD Application

A simple Spring Boot REST API project demonstrating CRUD operations using Spring Boot, Spring Data JPA, and MySQL (or H2).

🚀 Features
. Create a new student
. Get all students
. Update student details
. Delete student
. RESTful API structure
. Layered architecture (Controller → Service → Repository)

🛠️ Tech Stack
. Java 17
. Spring Boot
. Spring Data JPA
. Hibernate
. MySQL / H2 Database
. Maven

📁 Project Structure
src/main/java/com/example/crud
│
├── controller   → REST APIs
├── service      → Business logic
├── repository   → Database operations
├── model        → Entity classes
└── CrudApplication.java → Main class

🧑‍💻 API Endpoints
📌 Create Student
POST /students

📌 Get All Students
GET /students

📌 Update Student
PUT /students/{id}

📌 Delete Student
DELETE /students/{id}

📦 Sample JSON (Request Body)
{
  "name": "Garv",
  "email": "garv@example.com",
  "course": "Spring Boot"
}

⚙️ How to Run the Project
1️⃣ Clone Repository
git clone https://github.com/your-username/springboot-crud.git
2️⃣ Go to project folder
cd springboot-crud/crud
3️⃣ Run project
mvn spring-boot:run
🌐 Server Details
Base URL: http://localhost:8080
🧪 Testing APIs

You can test APIs using:

. Postman
. Thunder Client (VS Code)
. Browser (for GET requests)

📌 Learning Outcome
. Spring Boot REST API development
. Dependency Injection
. JPA/Hibernate basics
. Layered architecture design
. CRUD operations