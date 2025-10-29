# 🛍️ Sales System - Spring Boot + Thymeleaf

Web project developed with Spring Boot and Thymeleaf that implements a basic sales management system.
It allows user registration, authentication, and full administration (CRUD) of Customers, Users, Products, and Sales.
For each sale, the system displays details of the associated products.
---

## 🚀 Main features

- **User Login and Registration**

  - Functional Login and Registration Forms.
  - Credential validation and new user creation.

- **Maintenance Modules (Full CRUD)**

  - **Clients:** Register, edit, delete, and list clients.

  - **Users:** Manage registered accounts.

  - **Products:** Basic inventory control.

  - **Sales:** Record sales with their respective products.

- **Sales Details**
  - Each sale can be viewed to see the **products used**, with quantities and totals.

- **Web Interface with Thymeleaf**

  - Dynamic and user-friendly HTML templates, using Bootstrap for a clean design.
---

## 🧩 Project architecture

The system is based on an MVC architecture:

```
src/
└── main/
    ├── java/com/cibertec/app/
    │   ├── controller/       → Web controllers
    │   ├── entity/           → JPA Entities (Cliente, Producto, Usuario, Venta, DetalleVenta)
    │   ├── repository/       → JPARepository Interfaces
    │   └── service/impl/     → Business logic
    └── resources/
        ├── templates/        → Thymeleaf Views
        │   ├── cliente/
        │   ├── producto/
        │   ├── usuario/
        │   └── venta/
        ├── db/migration/     → Database Scripts (Flyway)
        └── application.properties
```

---

## ⚙️ Technologies Used

| Component  | Technology  |
|------------|-------------|
| Backend    | Spring Boot 3.5.7 |
| Frontend   | Thymeleaf + Bootstrap |
| Database  | MySQL 8 |
| ORM        | Spring Data JPA / Hibernate |
| Migrations  | Flyway |
| Language    | Java 21 |
| Additional Dependencies | Lombok, DevTools |

---

## 🔧 Configuration and execution

### 1️⃣ Clone the repository
```bash
git clone https://github.com/Lenin-LG/Sistema-de-Ventas---Spring-Boot-Thymeleaf.git
cd Sistema-de-Ventas--Spring-Boot-Thymeleaf
```

### 2️⃣ Configure the database
Edit the file `src/main/resources/application.properties` with your MySQL credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/DBVentas?createDatabaseIfNotExist=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=mysql
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 3️⃣ Acceder a la aplicación
Abre en tu navegador:

```
http://localhost:8091/
```

---


## 🧰 Example Flow

1. The user registers or logs in.
2. From the main panel, they can:
   - Register new customers or products.
   - Create a new sale by selecting products.
3. In the sales module, they can view the details of each sale (products, quantity, and total).
---

## 📚 Experience and Purpose

This project was developed as a **learning exercise** during a course at the institute.

This project allowed me to practice key concepts such as: 

- Layer integration in Spring Boot (Controller, Service, Repository)
- Using Thymeleaf to render dynamic views
- Managing simple sessions and persistence with MySQL
- Structuring professional projects with Maven
---

## 🏗️ Possible Future Improvements

- Implement security with Spring Security.

- Add roles and permissions (Admin, Salesperson).

- Improve the frontend design with Bootstrap 5 or Tailwind.

- Incorporate sales reports (PDF/Excel).

- Migrate to a REST API + separate frontend (Angular/React).
---

## 🧑‍💻 Author

**Lenin Laura Garcia**  
💼 Backend Developer   
📍 Lima, Perú  