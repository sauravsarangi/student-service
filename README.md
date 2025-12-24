# student-service

A simple Spring Boot service that exposes Student APIs.  
This service acts as the **provider** that returns:
- **All students** as a stream/list (multiple results)
- **Student by ID** (single result)

---

## Tech Stack
- Java 17+
- Spring Boot (Web or WebFlux depending on your implementation)
- Maven/Gradle

---

## APIs

### 1) Get all students (multiple students)
**GET** `/students`

**Example response**
```json
[
  { "id": "S1", "name": "Alex", "grade": "A" },
  { "id": "S2", "name": "Maya", "grade": "B" }
]
