# About

Originally developed in 2024 as an academic project.
Refactored and uploaded in 2026 for portfolio purposes.

# Building Claims Management API

REST API for managing buildings, units, and resident claims. Allows owners, tenants, and residents to register and track maintenance or issue claims within their buildings.

## Tech Stack

| Concern | Choice |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.3.4 |
| ORM | Spring Data JPA / Hibernate |
| Database | Microsoft SQL Server |
| Security | Spring Security + JWT |
| Build Tool | Maven |
| Utils | Lombok |

## Prerequisites

- Java 17+
- Maven 3.8+
- Microsoft SQL Server

## Setup & Running

```bash
# Build the project
mvn clean install

# Run
mvn spring-boot:run
```

The API will be available at `http://localhost:8080/api`.

## Domain

The system models the relationship between **buildings**, **units**, and the **people** who own or inhabit them:

- **Building** — contains multiple units
- **Unit** — identified by building code, floor, and number
- **Person** — can be an Owner, Tenant, or Resident of a unit
- **Claim** — filed by a person against a unit or common area, with status tracking and image support

### Claim lifecycle

`NEW` → `OPEN` → `IN_PROGRESS` → `DONE`  
_(can also transition to `DISMISSED` or `CANCELLED`)_

## Main Endpoints

### Authentication
| Method | Route | Description |
|--------|-------|-------------|
| POST | `/api/auth/login` | Login and obtain token |

### Buildings
| Method | Route | Description |
|--------|-------|-------------|
| GET | `/api/edificio/all` | List all buildings |
| GET | `/api/edificio/by/{id}` | Get building by ID |
| GET | `/api/edificio/by/persona?documento=&filtro=` | Buildings linked to a person (filter by `duenio`, `inquilino`, `habitante`) |
| GET | `/api/edificio/personasAt?codigoEdificio=&filtro=` | People in a building |
| POST | `/api/create/edificio` | Create building |
| DELETE | `/api/delete/edificio/{id}` | Delete building |

### Claims
| Method | Route | Description |
|--------|-------|-------------|
| GET | `/api/reclamo/all` | List all claims |
| GET | `/api/reclamo/by/{nroReclamo}` | Get claim by number |
| GET | `/api/reclamo/by/edificio/{codigo}` | Claims for a building |
| GET | `/api/reclamo/by/unidad?codigo=&piso=&numero=` | Claims for a unit |
| GET | `/api/reclamo/by/persona?documento=` | Claims by a person |
| GET | `/api/reclamo/by/duenio?documento=` | Claims filed by owners |
| GET | `/api/reclamo/by/inquilino?documento=` | Claims filed by tenants |
| GET | `/api/reclamo/by/habitante?documento=` | Claims filed by residents |
| GET | `/api/reclamo/filtrar/zonas-comunes/{codigo}` | Common area claims by building |
| GET | `/api/reclamo/{nroReclamo}/estado` | Get claim status |
| POST | `/api/userDo/reclamo` | Create claim |
| POST | `/api/userDo/add/reclamo/{nroReclamo}/imagen` | Add image to a claim |
| POST | `/api/reclamo/filterBy/` | Advanced filtering (date range, status, type, person, building) |
| PUT | `/api/update/reclamo/{nroReclamo}` | Update claim |
| PUT | `/api/update/reclamo/{nroReclamo}/estado` | Change claim status |
| DELETE | `/api/delete/reclamo/{nroReclamo}` | Delete claim |

## Project Structure

```
src/main/java/ar/edu/uade/
├── controller/       # REST endpoints (Building, Claim, Unit, Person, Auth)
├── service/          # Business logic (interfaces + implementations)
├── daos/             # JPA repositories
├── model/            # JPA entities (Building, Unit, Claim, Person, Image...)
├── dtos/             # Data transfer objects
├── views/            # Response projections
├── exceptions/       # Domain exceptions + GlobalExceptionHandler
├── security/         # Spring Security and JWT configuration
└── utils/            # Filters and utilities (ClaimFilter)
```

## Design Patterns

**Layered Architecture** — clear separation between controllers, services, DAOs, and models.

**DTO / View Pattern** — DTOs handle input and Views project the response, avoiding direct entity exposure.

**Global Exception Handling** — `GlobalExceptionHandler` centralizes domain error handling with appropriate HTTP responses.
