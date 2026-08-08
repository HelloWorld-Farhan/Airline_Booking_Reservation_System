# Airline Booking & Reservation System

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=java&logoColor=white"/>
  <img src="https://img.shields.io/badge/Spring_Boot-3.2-6DB33F?style=for-the-badge&logo=spring&logoColor=white"/>
  <img src="https://img.shields.io/badge/MySQL-005C84?style=for-the-badge&logo=mysql&logoColor=white"/>
  <img src="https://img.shields.io/badge/Apache_Kafka-231F20?style=for-the-badge&logo=apache-kafka&logoColor=white"/>
  <img src="https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white"/>
</p>

<p align="center">
  A robust, scalable, microservices-based <strong>Airline Booking & Reservation System</strong> built with Java 21, Spring Boot, Hibernate/JPA, and MySQL to manage flights, passengers, and bookings. 
</p>

---

## ✨ Features

- 🛫 **Flight Management:** Complete CRUD operations to manage available flights and seat capacity.
- 🧑‍✈️ **Passenger Management:** Handles passenger profiles securely.
- 🎫 **Booking Engine:** Dedicated service orchestrating the booking workflow.
- 📨 **Asynchronous Notifications:** Integrated **Apache Kafka** to decouple the booking engine from the notification service. When a booking is created, an event is published and consumed independently.
- 🛡️ **API Gateway & Security:** (Architecture ready) A single entry point for all clients, pre-configured for Spring Security with JWT authentication.
- 🔍 **Service Discovery:** Netflix Eureka server tracks all active microservices automatically.
- 📘 **Swagger OpenAPI:** Auto-generated API documentation for simple endpoint testing.

---

## 🏗️ Microservices Architecture

| Service | Port | Description |
|---|---|---|
| `api-gateway` | 8080 | Entry point routing requests to specific services. Handles JWT Auth. |
| `flight-service` | 8081 | Manages flight schedules, origins, destinations, and pricing. |
| `passenger-service` | 8082 | Manages passenger profiles. |
| `booking-service` | 8083 | Handles ticket creation and publishes events to Kafka. |
| `notification-service` | 8084 | Consumes Kafka events and simulates Email/SMS notifications. |
| `discovery-server` | 8761 | Netflix Eureka for service registry and discovery. |

---

## 📥 How to Run Locally

### Prerequisites
- **Java 21**
- **Maven**
- **Docker & Docker Compose**

### Step 1: Start Infrastructure (MySQL & Kafka)
Open your terminal in the root directory and run:
```bash
docker-compose up -d
```
*This will spin up a MySQL container, Apache Zookeeper, and an Apache Kafka broker.*

### Step 2: Build the Project
```bash
mvn clean install -DskipTests
```

### Step 3: Start Services
Start the services in the following order (either via your IDE or terminal):
1. `discovery-server`
2. `flight-service`, `passenger-service`, `booking-service`, `notification-service`
3. `api-gateway`

### Step 4: Test APIs
Navigate to the Swagger UI for any service, for example:
- **Flight Service API:** `http://localhost:8081/swagger-ui.html`
- **Passenger Service API:** `http://localhost:8082/swagger-ui.html`
- **Booking Service API:** `http://localhost:8083/swagger-ui.html`

Create a Flight, create a Passenger, and then create a Booking. Watch the console of the `notification-service` to see the Kafka event consumed in real-time!

---

## 👨‍💻 Author

**Farhan Khalid**  
📧 farhankhalid17968@gmail.com  
🔗 [LinkedIn](https://www.linkedin.com/in/farhan-khalid-117514259/)  
🐙 [GitHub](https://github.com/HelloWorld-Farhan)  
