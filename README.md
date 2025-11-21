📦 Store Management System – Backend (Spring Boot)

A complete Store Management System backend built using Java 17, Spring Boot, Spring Security (JWT), MySQL, and Role-Based Access Control.
This project provides secure APIs for Admin, Owner, and Users to manage stores, ratings, and authentication.

🚀 Features
🔐 Authentication & Security

Login & Signup with JWT

Role-Based Access (ADMIN / OWNER / USER)

Secure API Routing using Spring Security

BCrypt password encoder

🏬 Store Module

Add / Update / Delete store (Admin + Owner)

Get all stores

Get store by ID

Average ratings included

⭐ Rating Module

Users can give ratings to stores

Prevents multiple ratings by same user

Fetch store ratings

👤 User Module

Admin can list all users

Owner only sees stores they own

Profile-level access

🛠️ Tech Stack
Layer	Technology
Backend	Spring Boot 3, Java 17
Security	Spring Security 6 + JWT
Database	MySQL
Build Tool	Maven
Others	Lombok, JPA, Hibernate

Project Structure
src/main/java/com/fullstackintern/store
│
├── config
├── controller
├── dto
├── entity
├── exception
├── repository
├── security
├── service
└── StoreManagementApplication.java

Setup Instructions
1️⃣ Clone the repository
git clone https://github.com/Rohini4520/store-management-system.git

2️⃣ Configure MySQL

Create a database:

CREATE DATABASE store_management;


Update application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/store_management
spring.datasource.username=root
spring.datasource.password=your-password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

3️⃣ Run the project
mvn spring-boot:run

🔑 API Endpoints
Auth
Method	Endpoint	Description
POST	/auth/signup	Register user
POST	/auth/login	Login and receive JWT
Store
Method	Endpoint	Role	Description
POST	/stores	OWNER, ADMIN	Add Store
PUT	/stores/{id}	OWNER, ADMIN	Update Store
DELETE	/stores/{id}	ADMIN	Delete Store
GET	/stores	ALL	Get all stores
Ratings
Method	Endpoint	Role	Description
POST	/ratings/{storeId}	USER	Add rating
GET	/ratings/{storeId}	ALL	Fetch ratings
🧪 Postman Collection





✨ Author

Rohini Patil
Backend Developer (Spring Boot + MySQL + Security)
