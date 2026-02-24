# Spring Core User Management Project

A simple Spring Core project demonstrating:

- ✅ Java-Based Configuration
- ✅ Constructor Dependency Injection
- ✅ Layered Architecture (Controller → Service → Repository)
- ✅ Bean Lifecycle (init & destroy methods)
- ✅ Component Scanning

---

## 📌 Project Structure

org.example
│
├── config
│ └── AppConfig.java
│
├── controller
│ └── UserController.java
│
├── service
│ └── UserService.java
│
├── repository
│ └── UserRepository.java
│
├── db
│ └── DatabaseConnection.java
│
└── MainApp.java




## 🏗️ Architecture

Controller → Service → Repository

- **Controller Layer** → Handles user requests
- **Service Layer** → Contains business logic
- **Repository Layer** → Handles data operations
- **Configuration Layer** → Manages Spring Beans
