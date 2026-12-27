# API Gestión Bancaria — Spring Boot

API REST desarrollada con **Spring Boot** para la gestión de **clientes**, **cuentas bancarias** y **planes de pensiones**, utilizando **Spring Data JPA / Hibernate** y base de datos **H2 en memoria**.

---

## Tecnologías y herramientas

* **Java**
* **Spring Boot** (Spring Web, Spring Data JPA)
* **Hibernate** (ORM y generación automática de esquema)
* **H2 Database** (base de datos en memoria para desarrollo y pruebas)
* **Maven** (gestión de dependencias y empaquetado)
* **Postman** (pruebas de endpoints)

---

## Arquitectura y modelo de datos

El proyecto sigue una estructura estándar de Spring Boot con carga inicial automática de datos mediante `DataSeed` (por lo que es 100% reproducible al arrancar sin configuración externa).

* **Modelo relacional:**
  * `CLIENTES` (`1:N`) → `CUENTAS`: un cliente puede tener varias cuentas asociadas.
  * `CLIENTES` (`N:M`) ↔ `PLAN`: relación muchos a muchos gestionada mediante la tabla intermedia `CLIENTES_PLANES`.
* **Capa de servicio:** se incluye `CuentaService` / `CuentaServiceImpl` como ejemplo de separación entre la capa de controlador y la lógica de negocio.

![Modelo relacional en H2](screenshots/04-db-modelo-relacional.png)

---

## Cómo ejecutarlo en local

1. Clona el repositorio y entra en la carpeta del proyecto:
   ```bash
   git clone <URL_DE_TU_REPOSITORIO>
   cd api-gestion-bancaria