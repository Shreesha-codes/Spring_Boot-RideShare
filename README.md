# 🚗 RideShare Backend

A production-ready ride-sharing backend built with **Spring Boot**, **MongoDB**, and **JWT Authentication**. This application demonstrates clean architecture, role-based authorization, input validation, and comprehensive error handling.

---

## 📋 Features

✅ **JWT Authentication** - Secure token-based authentication  
✅ **Role-Based Authorization** - Separate permissions for Users and Drivers  
✅ **MongoDB Integration** - NoSQL database with Spring Data  
✅ **Input Validation** - Jakarta Bean Validation  
✅ **Global Exception Handling** - Consistent error responses  
✅ **BCrypt Password Encoding** - Secure password storage  
✅ **Clean Architecture** - Controller → Service → Repository pattern  
✅ **RESTful API Design** - Standard HTTP methods and status codes  

---

## 🛠️ Technology Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Security** - Authentication & Authorization
- **Spring Data MongoDB** - Database integration
- **JWT (jjwt 0.12.3)** - Token generation and validation
- **Jakarta Validation** - Input validation
- **Lombok** - Boilerplate reduction
- **Maven** - Dependency management

---

## 📁 Project Structure

```
src/main/java/org/example/rideshare/
├── config/              # Security and JWT configuration
│   ├── JwtAuthenticationFilter.java
│   └── SecurityConfig.java
├── controller/          # REST API endpoints
│   ├── AuthController.java
│   ├── RideController.java
│   └── DriverController.java
├── dto/                 # Data Transfer Objects
│   ├── RegisterRequest.java
│   ├── LoginRequest.java
│   ├── AuthResponse.java
│   ├── CreateRideRequest.java
│   ├── RideResponse.java
│   └── ErrorResponse.java
├── exception/           # Custom exceptions and global handler
│   ├── NotFoundException.java
│   ├── BadRequestException.java
│   ├── UnauthorizedException.java
│   └── GlobalExceptionHandler.java
├── model/               # MongoDB entities
│   ├── User.java
│   └── Ride.java
├── repository/          # Data access layer
│   ├── UserRepository.java
│   └── RideRepository.java
├── service/             # Business logic
│   ├── AuthService.java
│   ├── RideService.java
│   └── UserDetailsServiceImpl.java
├── util/                # Utility classes
│   └── JwtUtil.java
└── RideShareApplication.java
```

---

## 🚀 Getting Started

### Prerequisites

1. **Java 17+** - [Download](https://www.oracle.com/java/technologies/downloads/)
2. **Maven 3.6+** - [Download](https://maven.apache.org/download.cgi)
3. **MongoDB** - [Download](https://www.mongodb.com/try/download/community)

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd Spring_Boot-RideShare
   ```

2. **Start MongoDB**
   ```bash
   # Windows: Start MongoDB service
   # Mac/Linux: 
   mongod --dbpath /path/to/data
   ```

3. **Build the project**
   ```bash
   mvn clean install
   ```

4. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

5. **Verify the application is running**
   ```
   Application should start on http://localhost:8081
   ```

---

## 📚 API Documentation

### Base URL
```
http://localhost:8081
```

### Authentication Endpoints

#### 1. Register User
**POST** `/api/auth/register`

**Request Body:**
```json
{
  "username": "john",
  "password": "pass123",
  "role": "ROLE_USER"
}
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "username": "john",
  "role": "ROLE_USER"
}
```

**CURL:**
```bash
curl -X POST http://localhost:8081/api/auth/register \
-H "Content-Type: application/json" \
-d "{\"username\":\"john\",\"password\":\"pass123\",\"role\":\"ROLE_USER\"}"
```

---

#### 2. Login
**POST** `/api/auth/login`

**Request Body:**
```json
{
  "username": "john",
  "password": "pass123"
}
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "username": "john",
  "role": "ROLE_USER"
}
```

**CURL:**
```bash
curl -X POST http://localhost:8081/api/auth/login \
-H "Content-Type: application/json" \
-d "{\"username\":\"john\",\"password\":\"pass123\"}"
```

---

### Ride Endpoints (User)

#### 3. Create Ride
**POST** `/api/v1/rides`  
**Authorization:** ROLE_USER

**Headers:**
```
Authorization: Bearer <token>
```

**Request Body:**
```json
{
  "pickupLocation": "Koramangala",
  "dropLocation": "Indiranagar"
}
```

**Response:**
```json
{
  "id": "65a1b2c3d4e5f6g7h8i9j0k1",
  "userId": "65a1b2c3d4e5f6g7h8i9j0k2",
  "driverId": null,
  "pickupLocation": "Koramangala",
  "dropLocation": "Indiranagar",
  "status": "REQUESTED",
  "createdAt": "2025-01-20T12:00:00"
}
```

**CURL:**
```bash
curl -X POST http://localhost:8081/api/v1/rides \
-H "Authorization: Bearer <USER_TOKEN>" \
-H "Content-Type: application/json" \
-d "{\"pickupLocation\":\"Koramangala\",\"dropLocation\":\"Indiranagar\"}"
```

---

#### 4. Get User's Rides
**GET** `/api/v1/user/rides`  
**Authorization:** Required (any authenticated user)

**Headers:**
```
Authorization: Bearer <token>
```

**Response:**
```json
[
  {
    "id": "65a1b2c3d4e5f6g7h8i9j0k1",
    "userId": "65a1b2c3d4e5f6g7h8i9j0k2",
    "driverId": "65a1b2c3d4e5f6g7h8i9j0k3",
    "pickupLocation": "Koramangala",
    "dropLocation": "Indiranagar",
    "status": "ACCEPTED",
    "createdAt": "2025-01-20T12:00:00"
  }
]
```

**CURL:**
```bash
curl -X GET http://localhost:8081/api/v1/user/rides \
-H "Authorization: Bearer <USER_TOKEN>"
```

---

### Driver Endpoints

#### 5. View Pending Rides
**GET** `/api/v1/driver/rides/requests`  
**Authorization:** ROLE_DRIVER

**Headers:**
```
Authorization: Bearer <token>
```

**Response:**
```json
[
  {
    "id": "65a1b2c3d4e5f6g7h8i9j0k1",
    "userId": "65a1b2c3d4e5f6g7h8i9j0k2",
    "driverId": null,
    "pickupLocation": "Koramangala",
    "dropLocation": "Indiranagar",
    "status": "REQUESTED",
    "createdAt": "2025-01-20T12:00:00"
  }
]
```

**CURL:**
```bash
curl -X GET http://localhost:8081/api/v1/driver/rides/requests \
-H "Authorization: Bearer <DRIVER_TOKEN>"
```

---

#### 6. Accept Ride
**POST** `/api/v1/driver/rides/{rideId}/accept`  
**Authorization:** ROLE_DRIVER

**Headers:**
```
Authorization: Bearer <token>
```

**Response:**
```json
{
  "id": "65a1b2c3d4e5f6g7h8i9j0k1",
  "userId": "65a1b2c3d4e5f6g7h8i9j0k2",
  "driverId": "65a1b2c3d4e5f6g7h8i9j0k3",
  "pickupLocation": "Koramangala",
  "dropLocation": "Indiranagar",
  "status": "ACCEPTED",
  "createdAt": "2025-01-20T12:00:00"
}
```

**CURL:**
```bash
curl -X POST http://localhost:8081/api/v1/driver/rides/<RIDE_ID>/accept \
-H "Authorization: Bearer <DRIVER_TOKEN>"
```

---

#### 7. Complete Ride
**POST** `/api/v1/rides/{rideId}/complete`  
**Authorization:** Required (User or Driver of the ride)

**Headers:**
```
Authorization: Bearer <token>
```

**Response:**
```json
{
  "id": "65a1b2c3d4e5f6g7h8i9j0k1",
  "userId": "65a1b2c3d4e5f6g7h8i9j0k2",
  "driverId": "65a1b2c3d4e5f6g7h8i9j0k3",
  "pickupLocation": "Koramangala",
  "dropLocation": "Indiranagar",
  "status": "COMPLETED",
  "createdAt": "2025-01-20T12:00:00"
}
```

**CURL:**
```bash
curl -X POST http://localhost:8081/api/v1/rides/<RIDE_ID>/complete \
-H "Authorization: Bearer <TOKEN>"
```

---

## 🔒 Security

### JWT Token Format
```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

### Token Expiration
- Default: **24 hours** (86400000 ms)
- Configurable in `application.properties`

### Password Security
- All passwords are hashed using **BCrypt**
- Never stored in plain text

### Role-Based Access Control

| Endpoint | ROLE_USER | ROLE_DRIVER |
|----------|-----------|-------------|
| POST /api/auth/register | ✅ Public | ✅ Public |
| POST /api/auth/login | ✅ Public | ✅ Public |
| POST /api/v1/rides | ✅ | ❌ |
| GET /api/v1/user/rides | ✅ | ✅ |
| GET /api/v1/driver/rides/requests | ❌ | ✅ |
| POST /api/v1/driver/rides/{id}/accept | ❌ | ✅ |
| POST /api/v1/rides/{id}/complete | ✅ | ✅ |

---

## ⚠️ Error Handling

### Error Response Format
```json
{
  "error": "ERROR_TYPE",
  "message": "Detailed error message",
  "timestamp": "2025-01-20T12:00:00"
}
```

### Common Error Types

| Status Code | Error Type | Description |
|-------------|------------|-------------|
| 400 | VALIDATION_ERROR | Invalid input data |
| 400 | BAD_REQUEST | Business logic violation |
| 401 | UNAUTHORIZED | Invalid credentials or token |
| 403 | FORBIDDEN | Insufficient permissions |
| 404 | NOT_FOUND | Resource not found |
| 500 | INTERNAL_ERROR | Server error |

### Example Error Responses

**Validation Error:**
```json
{
  "error": "VALIDATION_ERROR",
  "message": "{pickupLocation=Pickup location is required}",
  "timestamp": "2025-01-20T12:00:00"
}
```

**Unauthorized:**
```json
{
  "error": "UNAUTHORIZED",
  "message": "Invalid username or password",
  "timestamp": "2025-01-20T12:00:00"
}
```

---

## 🧪 Testing the Application

### Complete Test Flow

1. **Register a User**
   ```bash
   curl -X POST http://localhost:8081/api/auth/register \
   -H "Content-Type: application/json" \
   -d "{\"username\":\"john\",\"password\":\"pass123\",\"role\":\"ROLE_USER\"}"
   ```

2. **Register a Driver**
   ```bash
   curl -X POST http://localhost:8081/api/auth/register \
   -H "Content-Type: application/json" \
   -d "{\"username\":\"driver1\",\"password\":\"pass123\",\"role\":\"ROLE_DRIVER\"}"
   ```

3. **Login as User** (save the token)
   ```bash
   curl -X POST http://localhost:8081/api/auth/login \
   -H "Content-Type: application/json" \
   -d "{\"username\":\"john\",\"password\":\"pass123\"}"
   ```

4. **Create a Ride**
   ```bash
   curl -X POST http://localhost:8081/api/v1/rides \
   -H "Authorization: Bearer <USER_TOKEN>" \
   -H "Content-Type: application/json" \
   -d "{\"pickupLocation\":\"Koramangala\",\"dropLocation\":\"Indiranagar\"}"
   ```

5. **Login as Driver** (save the token)
   ```bash
   curl -X POST http://localhost:8081/api/auth/login \
   -H "Content-Type: application/json" \
   -d "{\"username\":\"driver1\",\"password\":\"pass123\"}"
   ```

6. **View Pending Rides**
   ```bash
   curl -X GET http://localhost:8081/api/v1/driver/rides/requests \
   -H "Authorization: Bearer <DRIVER_TOKEN>"
   ```

7. **Accept Ride** (use ride ID from step 6)
   ```bash
   curl -X POST http://localhost:8081/api/v1/driver/rides/<RIDE_ID>/accept \
   -H "Authorization: Bearer <DRIVER_TOKEN>"
   ```

8. **Complete Ride**
   ```bash
   curl -X POST http://localhost:8081/api/v1/rides/<RIDE_ID>/complete \
   -H "Authorization: Bearer <DRIVER_TOKEN>"
   ```

9. **View User's Rides**
   ```bash
   curl -X GET http://localhost:8081/api/v1/user/rides \
   -H "Authorization: Bearer <USER_TOKEN>"
   ```

---

## ⚙️ Configuration

### application.properties

```properties
# Server Configuration
server.port=8081

# MongoDB Configuration
spring.data.mongodb.uri=mongodb://localhost:27017/rideshare
spring.data.mongodb.database=rideshare

# JWT Configuration
jwt.secret=mySecretKeyForJWTTokenGenerationAndValidationPleaseChangeInProduction
jwt.expiration=86400000

# Logging
logging.level.org.springframework.security=DEBUG
logging.level.org.example.rideshare=DEBUG
```

---

## 🏗️ Architecture

### Clean Architecture Pattern

```
┌─────────────────────────────────────────────┐
│           Controller Layer                  │
│  (REST API Endpoints, Validation)           │
└──────────────────┬──────────────────────────┘
                   │
┌──────────────────▼──────────────────────────┐
│           Service Layer                     │
│  (Business Logic, Authorization)            │
└──────────────────┬──────────────────────────┘
                   │
┌──────────────────▼──────────────────────────┐
│         Repository Layer                    │
│  (Data Access, MongoDB Queries)             │
└──────────────────┬──────────────────────────┘
                   │
┌──────────────────▼──────────────────────────┐
│            MongoDB                          │
│  (Data Persistence)                         │
└─────────────────────────────────────────────┘
```

### Ride Status Flow

```
REQUESTED → ACCEPTED → COMPLETED
    ↓           ↓           ↓
  User      Driver      Both
 creates   accepts    complete
```

---

##  Troubleshooting

### MongoDB Connection Error
**Error:** `MongoSocketOpenException`

**Solution:**
- Ensure MongoDB is running on `localhost:27017`
- Check firewall settings
- Verify connection string in `application.properties`

### JWT Token Invalid
**Error:** `401 Unauthorized`

**Solution:**
- Verify token format: `Authorization: Bearer <token>`
- Check token expiration (24 hours)
- Ensure secret key matches in config

### Validation Not Working
**Solution:**
- Verify `@Valid` annotation in controller
- Check DTO has validation annotations
- Ensure `spring-boot-starter-validation` dependency exists

---

##  License

This project is created for educational purposes as part of a Spring Boot learning exercise.

---

## 👥 Contributors

- Student Project - RideShare Backend Implementation

---

## Support

For issues or questions, please refer to the `agent.md` file for detailed implementation guidance.

---

**Built with ❤️ using Spring Boot**
