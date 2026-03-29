# 🔐 User Authentication System (Spring Boot)

A simple and functional **User Registration & Login System** built using **Spring Boot, Thymeleaf, and MySQL**.
This project demonstrates the complete flow of user authentication using MVC architecture.

---

## 🚀 Features

* 📝 User Registration
* 🔑 User Login Authentication
* 🚪 Logout Functionality
* 👤 Profile Page after login
* 💾 Data stored in MySQL database
* 🔄 MVC Architecture (Controller → Service → Repository)

---

## 🛠 Tech Stack

* **Java**
* **Spring Boot**
* **Spring Data JPA (Hibernate)**
* **Thymeleaf**
* **MySQL**
* **Maven**

---

## 📂 Project Structure

src/
├── main/
│   ├── java/com/rohit/main
│   │   ├── controllers
│   │   ├── services
│   │   ├── repositories
│   │   └── entities
│   └── resources
│       ├── templates
│       └── application.properties

---

## ⚙️ Setup Instructions

1. Clone the repository

   git clone https://github.com/rohitshaw0110-dev/login-registration-system-springboot.git

2. Open in STS / IntelliJ

3. Configure MySQL in `application.properties`

   spring.datasource.url=jdbc:mysql://localhost:3306/reglogin_db
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   
5. Run the project

6. Open browser:

   http://localhost:8080

## 📌 Future Improvements

* 🔐 Password Encryption (BCrypt)
* 🛡️ Spring Security Integration
* ✅ Form Validation
* 🎨 UI Improvements

---

## 👨‍💻 Author

**Rohit Shaw**
