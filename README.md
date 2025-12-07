# 🚀 Online Shopping Platform — Microservices Architecture

![Java](https://img.shields.io/badge/Java-21-blue)  
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.5-brightgreen)  
![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-2025.0.0-lightgrey)  
![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)

---

A fully cloud-native **microservices-based shopping application** built using Java 17, Spring Boot, and Spring Cloud.  
Designed to demonstrate production-grade architecture with **security, scalability, resilience, and observability**.

---

## ✨ Features

- Microservices Architecture with Domain Separation
- API Gateway for secure routing & centralized entry point
- Eureka Server for dynamic Service Discovery
- Spring Cloud Config Server for centralized configuration
- OAuth2/JWT Security with Keycloak
- MongoDB / MySQL as Polyglot Persistence Layer
- Asynchronous Event-Driven Architecture using Kafka
- Redis caching for performance improvement
- Resilience4J for failure handling:
  - Circuit Breaker
  - Retry
  - Time Limiter
  - Rate Limiter
- Observability Stack:
  - Prometheus (Metrics)
  - Grafana (Dashboards)
  - OpenTelemetry (Tracing)
- Containerized using Docker, deployable to Kubernetes

---

## 🧩 Microservices

| Service                | Tech Stack                   | Purpose                          |
|------------------------|------------------------------|----------------------------------|
| API Gateway            | Spring Cloud Gateway         | Routing, Authentication, Filters |
| Config Server          | Spring Cloud Config (FS/Git) | Centralized configs              |
| Eureka Server          | Netflix Eureka               | Service registry                 |
| Product Service        | Spring Boot + MongoDB        | Product CRUD                     |
| Order Service          | Spring Boot + MySQL + Kafka  | Order workflow orchestration     |
| Inventory Service      | Spring Boot + MongoDB        | Stock validation                 |
| Payment Service (Mock) | Spring Boot                  | Payment simulation               |
| Notification Service   | Kafka Consumer               | Event-based notifications        |

> Additional services can be plugged in seamlessly.

---

## 🔐 Security

- OAuth2 Authorization + JWT Authentication via Keycloak
- Role-Based Access Control (RBAC)
- Token validation at API Gateway level

---

## 🧱 Architecture Overview

```text
[Client/UI]
     |
     v
---------------------
|   API Gateway     |
---------------------
  |        |       |
  v        v       v
Product  Order   Inventory
  |        |       |
 Mongo   MySQL   Mongo
           |
          Kafka --> Notification Service
````

---

## 💾 Database & Messaging

| Service   | Technology   |
|-----------|--------------|
| Product   | MongoDB      |
| Inventory | MongoDB      |
| Order     | MySQL        |
| Caching   | Redis        |
| Messaging | Apache Kafka |

---

## 📊 Observability

| Feature       | Tool                 |
|---------------|----------------------|
| Metrics       | Prometheus           |
| Dashboards    | Grafana              |
| Tracing       | OpenTelemetry        |
| Health Checks | Spring Boot Actuator |

---

## 🧪 Testing Strategy

* JUnit 5
* Mockito
* REST-Assured
* WireMock for stubs
* TestContainers for DB + Kafka

---

## 🛠️ Tech Stack

Java 17, Spring Boot, Spring Cloud, Eureka, Config Server, API Gateway, Keycloak, Kafka, MongoDB, MySQL, Redis, Docker, Jenkins, Prometheus, Grafana, OpenTelemetry, Maven, Git

---

## ▶️ Running the Application (Local)

```sh
git clone https://github.com/s-k-5/online-shopping-app.git
cd online-shopping-app

# Start all infrastructure containers
docker-compose up -d

# Start individual microservices
mvn spring-boot:run -pl services/product-service
mvn spring-boot:run -pl services/api-gateway
...
```

Swagger Docs will be available per service, example:

```
http://localhost:<service-port>/swagger-ui.html
```

---

## 📌 Future Enhancements

- Automated CI/CD with Jenkins pipelines
- Deployment on Kubernetes (AWS EKS)
- Payment gateway integration
- BFF Layer for UI apps

---

## 👤 Author

##### Sandeep

[![GitHub](https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/s-k-5)  
[![LinkedIn](https://img.shields.io/badge/LinkedIn-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/sandeep-kumar-s05/)  
[![Email](https://img.shields.io/badge/Email-D14836?style=for-the-badge&logo=gmail&logoColor=white)](mailto:sandeepshekhar999@gmail.com)

---
