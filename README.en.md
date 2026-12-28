**Español** | [English](README.en.md)

# Banking Management API — Spring Boot

REST API built with **Spring Boot** to manage **customers**, **bank accounts**, and **pension plans**, using **Spring Data JPA / Hibernate** and an **in-memory H2 database**.

Origin: originally developed in class as part of the **Proyecto Intermodular** module.

---

## Tech Stack and Tools

- **Java**
- **Spring Boot** (Spring Web, Spring Data JPA)
- **Hibernate** (ORM and automatic schema generation)
- **H2 Database** (in-memory database for development and testing)
- **Maven** (dependency management and packaging)
- **Postman** (endpoint testing)

---

## Architecture and Data Model

The project follows a standard Spring Boot layout with automatic initial data loading via `DataSeed` (making it 100% reproducible on startup without external configuration).

- **Relational model:**
  - `CLIENTES` (`1:N`) → `CUENTAS`: a customer can have multiple associated accounts.
  - `CLIENTES` (`N:M`) ↔ `PLAN`: many-to-many relationship managed through the `CLIENTES_PLANES` join table.
- **Service layer:** includes `CuentaService` / `CuentaServiceImpl` as an example of separating controllers from business logic.

---

## Screenshots

| GET accounts (200) | Add plan to customer (200) | Remove plan from customer (200) |
| :---: | :---: | :---: |
| ![GET accounts 200](screenshots/01-get-cuentas-200.png) | ![Customer plan add 200](screenshots/02-cliente-plan-add-200.png) | ![Customer plan remove 200](screenshots/03-cliente-plan-remove-200.png) |

| Account not found (404) | H2 relational model |
| :---: | :---: |
| ![Account not found 404](screenshots/04-cuenta-not-found-404.png) | ![H2 relational model](screenshots/05-db-modelo-relacional.png) |

---

## Running Locally

1. Clone the repository and enter the project directory:
   ```bash
   git clone <YOUR_REPOSITORY_URL>
   cd api-gestion-bancaria