# 🚖 Ride-Sharing System (Uber-like Backend)

A **scalable, real-time ride-sharing backend system** built using modern distributed system principles.
This project demonstrates **event-driven architecture, geo-spatial querying, and real-time communication**.

---

## 🚀 Features

* 📍 Real-time driver location tracking
* 🎯 Nearest driver matching using **Redis GEO**
* ⚡ Event-driven architecture with **Kafka**
* 🔒 Concurrency-safe driver assignment
* 🧾 Trip lifecycle management (REQUESTED → STARTED → COMPLETED)
* 📡 Real-time updates using **WebSockets**
* 🗄️ Persistent storage with **MySQL**

---

## 🧠 System Architecture

```
Driver → API → Kafka → Consumer
                         ↓
                 Redis (Geo Storage)
                         ↓
                Matching Engine
                         ↓
                  MySQL (Trips)
                         ↓
                WebSocket (Live Updates)
                         ↓
                      Client
```

---

## 🧩 Tech Stack

* **Backend:** Java, Spring Boot
* **Messaging:** Kafka
* **Cache / Geo Queries:** Redis (GEO)
* **Database:** MySQL
* **Real-time:** WebSockets (STOMP + SockJS)
* **Containerization:** Docker

---

## 📌 Core Components

### 1. Driver Service

* Receives driver location updates
* Publishes events to Kafka

### 2. Kafka

* Streams location updates asynchronously
* Decouples services for scalability

### 3. Consumer Service

* Consumes Kafka events
* Updates Redis GEO index
* Pushes updates via WebSocket

### 4. Redis (Geo-Spatial Engine)

* Stores live driver locations
* Performs fast radius-based queries

### 5. Matching Engine

* Finds nearest available drivers
* Ensures no double assignment using transactional logic

### 6. Trip Service

* Manages ride lifecycle
* Stores trip data in MySQL

### 7. WebSocket Layer

* Pushes real-time driver updates to clients
* Eliminates polling

---

## 🔄 API Endpoints

### 📍 Update Driver Location

```
POST /driver/location
```

```json
{
  "driverId": "D1",
  "latitude": 18.5204,
  "longitude": 73.8567
}
```

---

### 🔍 Find Nearby Drivers

```
GET /driver/nearby?lat=18.5204&lon=73.8567&radius=5
```

---

### 🚖 Request Ride

```
POST /ride/request
```

```json
{
  "riderId": "R1",
  "latitude": 18.5204,
  "longitude": 73.8567
}
```

---

## 🧪 Running the Project

### 1. Start Infrastructure (Docker)

```bash
docker compose up -d
```

Services:

* Redis → 6379
* Kafka → 9092
* MySQL → 3306

---

### 2. Run Spring Boot App

```bash
mvn spring-boot:run
```

---

### 3. Test Flow

1. Send driver location
2. Verify Redis GEO storage
3. Request ride
4. Check MySQL for trip creation

---

## 🗺️ Real-Time Tracking (Frontend)

* Open `map.html`
* Connects via WebSocket
* Displays live driver movement on map (Leaflet)

---

## 🧠 Key Concepts Demonstrated

* Event-driven architecture (Kafka)
* Geo-spatial indexing (Redis GEO)
* Distributed system design
* Concurrency handling (driver assignment)
* Real-time communication (WebSockets)
* Scalability via service decoupling

---

## ⚠️ Challenges Solved

* Avoided double driver assignment using transactional logic
* Handled high-frequency location updates efficiently
* Reduced latency using in-memory geo queries
* Eliminated polling with push-based updates

---

## 🚀 Future Improvements

* Surge pricing algorithm
* Driver ETA calculation
* Load balancing & service scaling
* Authentication & authorization (JWT)
* Kubernetes deployment

---

## 📊 Project Highlights

* Designed **low-latency matching system (<50ms)**
* Implemented **real-time streaming pipeline**
* Built **scalable microservices-ready architecture**


