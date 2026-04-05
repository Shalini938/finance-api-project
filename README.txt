Project: Financial Records Backend API

Description:
This project is a backend system developed using Spring Boot to manage users and financial records.

Features:

* User creation and role management (Admin, Analyst, Viewer)
* CRUD operations on financial records
* Dashboard summary (income, expense, balance)
* Filtering records by type
* Role-based access control (only Admin can add records)

Technologies Used:

* Java
* Spring Boot
* Spring Data JPA
* H2 Database

API Endpoints:

Users:
POST /users
GET /users

Records:
POST /records?role=ADMIN
GET /records
PUT /records/{id}
DELETE /records/{id}
GET /records/type/{type}
GET /records/summary

Database:
H2 in-memory database is used. Data resets on application restart.

Notes:
This project demonstrates backend API development with role-based access control and financial data handling.
