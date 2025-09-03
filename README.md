# CS 4010 – Web Development with Java (Assignments HW1–HW5)

## 📌 Course Overview
This repository contains five assignments completed for **CS 4010: Web Development with Java**.  
The projects build full-stack applications incrementally using **Spring Boot (Java, PostgreSQL)** for the backend and **React** for the frontend.

---

## 📂 Assignments

### **HW1 – Pet Entity with JPA Relationships**
- **Goal:** Extend `cardatabase` project with a new `Pet` entity【103†source】.
- **Key Features:**
  - Implemented `Pet` class with fields: `id`, `name`, `species`, `dob`, and `owner`.
  - Configured **one-to-many relationship** between Owner–Pet and Owner–Car.
  - Inserted at least 10 rows each into `owner`, `car`, and `pet` tables on startup.
  - Logged all pets’ info to the console using `logger.info`.
- **Database Configuration:**
  - DB: `cardb`, Port: `5432`, User: `postgres`, Password: `postgres`

---

### **HW2 – Custom REST Endpoints**
- **Goal:** Replace auto-generated Spring Data REST endpoints with custom controllers【104†source】.
- **Key Features:**
  - Disabled Spring Data REST (`spring-boot-starter-data-rest` removed).
  - Implemented manual endpoints for:
    - **Car**: GET, POST, PUT, DELETE
    - **Owner**: GET, POST, PUT, DELETE
  - Verified all 8 endpoints on Swagger UI (`http://localhost:8080/swagger-ui/index.html`).
- **Database Configuration:** Same as HW1

---

### **HW3 – JWT Authentication**
- **Goal:** Secure school API endpoints with JWT authentication【105†source】.
- **Key Features:**
  - Added `AppUser` entity and repository.
  - Inserted at least 2 users (`user/user` and `admin/admin`) with **bcrypt password hashing**.
  - Configured `SecurityConfig` with Spring Security.
  - Implemented `/login` endpoint returning JWT tokens.
  - Required JWT in Authorization header for all Student CRUD endpoints.
  - Tested login and access via Postman (valid/invalid scenarios).

---

### **HW4 – React Frontend with Search**
- **Goal:** Extend React frontend (`school-web`) with live search filtering【106†source】.
- **Key Features:**
  - Added `SearchBox` component above student table.
  - Implemented dynamic filtering on **StudentId, Name, Major** (excludes Year).
  - Search updates table rows in real-time on every keystroke.
  - Connected to Spring Boot backend (`school-api`) on port 8080.
- **Frontend Setup:**
  ```bash
  npm install
  npm start
  ```

---

### **HW5 – React Login with JWT Integration**
- **Goal:** Add authentication to the React frontend (extends HW4 + HW3)【107†source】.
- **Key Features:**
  - Added `Login` component as default landing page.
  - Login accepts `username`/`password`, authenticates via backend, and retrieves JWT.
  - After login, JWT is stored and used for Student API requests.
  - Added **Sign Out** button to clear JWT and return to Login page.
  - Integrated backend (Spring Boot with JWT) + frontend (React with login flow).
- **Submission Requirements:** Both HW3 (backend) and HW5 (frontend) projects must be submitted.

---

## ⚙️ Setup Instructions
1. **Backend (Spring Boot)**
   - Open project in IntelliJ IDEA.
   - Configure PostgreSQL connection as specified.
   - Run the Spring Boot application (`mvn spring-boot:run` or IntelliJ run).

2. **Frontend (React, for HW4–HW5)**
   - Navigate to project folder.
   - Run:
     ```bash
     npm install
     npm start
     ```

---

## 👨‍💻 Author
- **Thanh Dat Nguyen**  
  University of Missouri–St. Louis  
  Course: CS 4010 – Web Development with Java  
  Instructor: Prof. Mainali

---
