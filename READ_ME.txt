# Smart Campus REST API (JAX-RS)

## Overview

This project implements a RESTful API for a **Smart Campus system** using **JAX-RS (Jersey)** and an **embedded Grizzly server**. The API manages Rooms, Sensors, and Sensor Readings, allowing facilities managers and automated systems to interact with campus infrastructure.

The system follows REST principles including:

* Resource-based architecture
* Proper HTTP methods and status codes
* Stateless communication
* Structured JSON responses

---

## How to Run the Project

1. Open the project in NetBeans or IntelliJ
2. Ensure Maven dependencies are installed
3. Run the main class:

```
SmartCampusAPI.java
```

4. The server will start at:

```
http://localhost:8080/api/v1
```

---

## Sample CURL Commands

### 1. Create a Room

```
curl -X POST http://localhost:8080/api/v1/rooms \
-H "Content-Type: application/json" \
-d '{"id":"LIB-301","name":"Library Room","capacity":50}'
```

### 2. Create a Sensor

```
curl -X POST http://localhost:8080/api/v1/sensors \
-H "Content-Type: application/json" \
-d '{"id":"TEMP-001","type":"Temperature","status":"ACTIVE","roomId":"LIB-301"}'
```

### 3. Get All Sensors

```
curl http://localhost:8080/api/v1/sensors
```

### 4. Filter Sensors by Type

```
curl http://localhost:8080/api/v1/sensors?type=Temperature
```

### 5. Add Sensor Reading

```
curl -X POST http://localhost:8080/api/v1/sensors/TEMP-001/readings \
-H "Content-Type: application/json" \
-d '{"id":"r1","timestamp":1710000000,"value":23.5}'
```

---

# Coursework Questions & Answers

---

## Part 1

### Q1: JAX-RS Resource Lifecycle

By default, JAX-RS creates a new instance of a resource class for each incoming HTTP request. This ensures thread safety since each request is handled independently.

However, this design means shared data structures (such as HashMaps storing rooms and sensors) must be static or globally accessible. Without proper handling, concurrent access could lead to race conditions. Therefore, care must be taken when modifying shared data.

---

### Q2: HATEOAS

Hypermedia (HATEOAS) allows APIs to include links inside responses, guiding clients dynamically.

Instead of relying on static documentation, clients can navigate the API through links. This improves flexibility, reduces coupling, and allows APIs to evolve without breaking clients.

---

## Part 2

### Q1: Returning IDs vs Full Objects

Returning only IDs reduces bandwidth usage and improves performance, especially for large datasets. However, returning full objects provides more context and reduces additional requests from the client.

In this API, full objects are returned for better usability.

---

### Q2: DELETE Idempotency

DELETE is idempotent because sending the same DELETE request multiple times results in the same outcome: the resource remains deleted.

If the room does not exist, the API returns a consistent response (e.g., 404), ensuring predictable behavior.

---

## Part 3

### Q1: @Consumes Explanation

The @Consumes(MediaType.APPLICATION_JSON) annotation ensures that only JSON requests are accepted.

If a client sends data in another format (e.g., text/plain or XML), JAX-RS automatically returns a **415 Unsupported Media Type** error.

---

### Q2: QueryParam vs PathParam

Using query parameters (e.g., `/sensors?type=CO2`) is more flexible for filtering because:

* It allows optional filtering
* It supports multiple filters easily
* It keeps the resource path clean

Path parameters are better suited for identifying specific resources, not filtering collections.

---

## Part 4

### Q1: Sub-Resource Locator Benefits

The Sub-Resource Locator pattern allows splitting complex APIs into smaller, manageable classes.

Instead of handling all logic in one large class, each resource (e.g., readings) is handled separately. This improves maintainability, readability, and scalability.

---

### Q2: Data Consistency

When a new sensor reading is added, the system updates the sensor's currentValue field.

This ensures consistency between historical data and real-time sensor state.

---

## Part 5

### Q1: HTTP 409 Conflict

A 409 Conflict is returned when attempting to delete a room that still contains sensors. This prevents orphaned data and ensures data integrity.

---

### Q2: Why 422 Instead of 404

HTTP 422 is more appropriate because the request itself is valid, but the referenced resource inside the payload does not exist.

A 404 would imply the endpoint itself is invalid, which is not the case.

---

### Q3: HTTP 403 Forbidden

A 403 status is used when a sensor is in MAINTENANCE mode and cannot accept new readings.

This represents a valid request that is not allowed due to system state.

---

### Q4: Security Risk of Stack Traces

Exposing internal stack traces can reveal:

* Class names
* File structure
* Internal logic

This information can be exploited by attackers. Therefore, the API returns a generic 500 error message instead.

---

### Q5: Logging with Filters

Using JAX-RS filters allows logging to be handled centrally.

Instead of adding logging code in every endpoint, filters automatically log all requests and responses, improving maintainability and reducing duplication.

---

## Conclusion

This project demonstrates a complete RESTful API using JAX-RS, including:

* Resource management
* Nested resources
* Error handling
* Logging
* REST best practices

The system is lightweight, scalable, and follows industry standards.
