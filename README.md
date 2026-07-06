# Community Fitness REST API

A **Java EE RESTful web service** for managing a community fitness centre. It exposes a clean JSON API for
handling **members**, **membership plans**, and **payments**, backed by a relational database through JPA /
Hibernate. Built with **JAX-RS (RESTEasy)** and deployed as a WAR to a Java servlet container.

<p align="left">
  <img alt="Java" src="https://img.shields.io/badge/Java-8%2B-orange?logo=openjdk&logoColor=white">
  <img alt="JAX-RS" src="https://img.shields.io/badge/JAX--RS-RESTEasy-CC0000?logo=redhat&logoColor=white">
  <img alt="JPA" src="https://img.shields.io/badge/JPA-Hibernate-59666C?logo=hibernate&logoColor=white">
  <img alt="MySQL" src="https://img.shields.io/badge/MySQL-database-4479A1?logo=mysql&logoColor=white">
  <img alt="REST" src="https://img.shields.io/badge/API-REST%2FJSON-25A162">
</p>

---

## Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Domain Model](#domain-model)
- [Tech Stack](#tech-stack)
- [API Reference](#api-reference)
- [Getting Started](#getting-started)
- [Example Requests](#example-requests)
- [Project Structure](#project-structure)
- [License](#license)

---

## Overview

The Community Fitness REST API models the day-to-day data of a gym or fitness centre. Each **member** is
assigned a **membership plan** and can have a history of **payments**. The service exposes CRUD-style
endpoints over HTTP that return and accept JSON, making it easy to plug into a web or mobile front end.

The persistence layer uses JPA (Hibernate) so the same code runs against any supported relational database;
the reference configuration targets MySQL. Entity relationships are mapped bidirectionally and serialised
safely to JSON using Jackson managed/back references to avoid infinite recursion.

## Features

- 🧑‍🤝‍🧑 **Member management** — create, read, and update gym members with contact details and fitness goals.
- 🎟️ **Membership plans** — define plans with a description and cost, and list the members on each plan.
- 💳 **Payments** — record payments against members and query a member's full payment history.
- 🔗 **Relational integrity** — `Member ↔ MembershipPlan` (many-to-one) and `Member ↔ Payment` (one-to-many)
  mappings with cascade and orphan-removal handling.
- 🔄 **Safe JSON serialisation** — bidirectional relationships handled with `@JsonManagedReference` /
  `@JsonBackReference`.
- 🗄️ **Database-agnostic persistence** — standard JPA with Hibernate; auto-DDL keeps the schema in sync.

## Domain Model

```
 MembershipPlan 1 ────────< * Member 1 ────────< * Payment
   - id                      - id                  - id
   - planId                  - name                - date
   - description             - phoneNumber         - amount
   - totalCost               - address             - member (FK)
                             - fitnessGoal
                             - membershipPlan (FK)
```

- A **MembershipPlan** can be held by many **Members**.
- A **Member** can have many **Payments**.

## Tech Stack

| Layer          | Technology                                   |
| -------------- | -------------------------------------------- |
| Language       | Java                                         |
| Web / REST     | JAX-RS via **RESTEasy** (`HttpServletDispatcher`) |
| Persistence    | JPA 2.1 with **Hibernate**                   |
| Database       | MySQL (configurable in `persistence.xml`)    |
| JSON binding   | Jackson                                      |
| Packaging      | WAR, deployed to a servlet container (e.g. WildFly / Tomcat + RESTEasy) |

## API Reference

Base path: `/<context-root>/restful-services/fitness`

### Members

| Method | Endpoint                     | Description                    |
| ------ | ---------------------------- | ------------------------------ |
| GET    | `/members`                   | List all members               |
| GET    | `/members/{id}`              | Get a member by ID             |
| POST   | `/members`                   | Create a new member            |
| PUT    | `/members/{id}`              | Update an existing member      |

### Membership Plans

| Method | Endpoint                     | Description                    |
| ------ | ---------------------------- | ------------------------------ |
| GET    | `/plans`                     | List all membership plans      |
| GET    | `/plans/{id}`                | Get a plan by ID               |
| POST   | `/plans`                     | Create a new plan              |
| PUT    | `/plans/{id}`                | Update an existing plan        |

### Payments

| Method | Endpoint                          | Description                        |
| ------ | --------------------------------- | ---------------------------------- |
| GET    | `/payments`                       | List all payments                  |
| GET    | `/payments/member/{memberId}`     | List a member's payment history    |
| POST   | `/payments`                       | Record a new payment               |

All endpoints produce/consume `application/json`.

## Getting Started

### Prerequisites

- **JDK 8+**
- **MySQL** running locally
- A Java servlet container with **RESTEasy** (e.g. WildFly/JBoss, or Tomcat with the RESTEasy libraries)
- **Maven or Ant / your IDE's WAR export** to build the deployable archive

### 1. Create the database

```sql
CREATE DATABASE fitnessdb;
```

### 2. Configure the datasource

Connection settings live in [`src/META-INF/persistence.xml`](src/META-INF/persistence.xml):

```xml
<property name="javax.persistence.jdbc.url"      value="jdbc:mysql://127.0.0.1:3306/fitnessdb?serverTimezone=UTC"/>
<property name="javax.persistence.jdbc.user"     value="root"/>
<property name="javax.persistence.jdbc.password" value="root"/>
```

Update the user/password to match your local MySQL. Hibernate's `hbm2ddl.auto=update` creates the tables
automatically on first run.

### 3. Build & deploy

Package the project as a WAR and deploy it to your servlet container. The REST endpoints are served under the
`resteasy.servlet.mapping.prefix` configured in [`web.xml`](web.xml): **`/restful-services`**.

Once deployed, the API is available at:

```
http://localhost:8080/<context-root>/restful-services/fitness/...
```

## Example Requests

```bash
# List all members
curl http://localhost:8080/community-fitness/restful-services/fitness/members

# Create a membership plan
curl -X POST http://localhost:8080/community-fitness/restful-services/fitness/plans \
  -H "Content-Type: application/json" \
  -d '{ "planId": 1, "description": "Annual Gold", "totalCost": 499.99 }'

# Create a member
curl -X POST http://localhost:8080/community-fitness/restful-services/fitness/members \
  -H "Content-Type: application/json" \
  -d '{ "name": "Jane Doe", "phoneNumber": "0871234567", "address": "Dublin", "fitnessGoal": "Build strength" }'

# Record a payment
curl -X POST http://localhost:8080/community-fitness/restful-services/fitness/payments \
  -H "Content-Type: application/json" \
  -d '{ "date": "2024-01-15", "amount": 49.99, "member": { "id": 1 } }'
```

## Project Structure

```
src/
├── com/communityfitness/
│   ├── model/
│   │   ├── Member.java            # Member entity (JPA)
│   │   ├── MembershipPlan.java    # Membership plan entity
│   │   └── Payment.java           # Payment entity
│   ├── rest/
│   │   └── FitnessResource.java   # JAX-RS resource — all REST endpoints
│   └── service/
│       └── FitnessService.java    # JPA data-access / service layer
└── META-INF/
    └── persistence.xml            # JPA persistence unit + datasource
web.xml                            # RESTEasy servlet + mapping configuration
```

## License

Released under the [MIT License](LICENSE).
