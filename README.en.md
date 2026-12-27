# Banking Management API — Spring Boot

[Leer en español](README.md)

REST API built with **Spring Boot** to manage **customers** (`CLIENTES`), **bank accounts** (`CUENTAS`), and **pension plans** (`PLAN`), using **Spring Data JPA / Hibernate** and an in-memory **H2** database.

---

## Tech Stack & Tools

* **Java**
* **Spring Boot** (Spring Web, Spring Data JPA)
* **Hibernate** (ORM and automatic schema generation)
* **H2 Database** (in-memory database for development and testing)
* **Maven** (dependency management and build tool)
* **Postman** (API endpoint testing)

---

## Architecture & Data Model

The project follows a standard Spring Boot structure with automatic initial data loading via `DataSeed`, making it 100% reproducible on startup with no external database setup required.

* **Relational model:**
  * `CLIENTES` (`1:N`) → `CUENTAS`: a customer can have multiple associated bank accounts.
  * `CLIENTES` (`N:M`) ↔ `PLAN`: many-to-many relationship handled through the join table `CLIENTES_PLANES`.
* **Service layer:** includes `CuentaService` / `CuentaServiceImpl` as an example of separating controller endpoints from business logic.

![Relational model in H2](screenshots/04-db-modelo-relacional.png)

---

## Running Locally

1. Clone the repository and navigate to the project directory:
   ```bash
   git clone <YOUR_REPOSITORY_URL>
   cd api-gestion-bancaria