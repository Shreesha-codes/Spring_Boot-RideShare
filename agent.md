# 🚗 RideShare Backend - Complete Implementation Guide

> **Student Reference Document**: This guide provides step-by-step instructions to build a production-ready ride-sharing backend with Spring Boot, MongoDB, JWT authentication, and comprehensive error handling.

---

## 📋 Table of Contents

1. [Prerequisites & Setup](#prerequisites--setup)
2. [Project Structure Creation](#project-structure-creation)
3. [Maven Configuration](#maven-configuration)
4. [Application Configuration](#application-configuration)
5. [Domain Models](#domain-models)
6. [Repository Layer](#repository-layer)
7. [DTOs (Data Transfer Objects)](#dtos-data-transfer-objects)
8. [Exception Handling](#exception-handling)
9. [JWT Utility](#jwt-utility)
10. [Security Configuration](#security-configuration)
11. [Service Layer](#service-layer)
12. [Controller Layer](#controller-layer)
13. [Main Application Class](#main-application-class)
14. [Testing the Application](#testing-the-application)
15. [Common Issues & Solutions](#common-issues--solutions)

---

## Prerequisites & Setup

### Required Software

1. **Java Development Kit (JDK) 17+**
   - Download from: https://www.oracle.com/java/technologies/downloads/
   - Verify: `java -version`

2. **Maven 3.6+**
   - Download from: https://maven.apache.org/download.cgi
   - Verify: `mvn -version`

3. **MongoDB**
   - Download from: https://www.mongodb.com/try/download/community
   - Start MongoDB service on `localhost:27017`
   - Verify: `mongosh` (MongoDB Shell)

4. **IDE (Recommended)**
   - IntelliJ IDEA Community Edition
   - VS Code with Java Extension Pack

### Initial Setup

```bash
# Navigate to project directory
cd c:\Users\LENOVO\OneDrive\Desktop\Spring_Boot-RideShare

# Ensure MongoDB is running
# Windows: Check Services for MongoDB
# Mac/Linux: sudo systemctl status mongod
```

---

## Project Structure Creation

Create the following folder structure **exactly as shown**:

```
Spring_Boot-RideShare/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── org/
│   │   │       └── example/
│   │   │           └── rideshare/
│   │   │               ├── model/
│   │   │               ├── repository/
│   │   │               ├── service/
│   │   │               ├── controller/
│   │   │               ├── config/
│   │   │               ├── dto/
│   │   │               ├── exception/
│   │   │               └── util/
│   │   └── resources/
│   │       └── application.properties
├── pom.xml
└── README.md
```

**Why this structure?**
- `model/`: Database entities (User, Ride)
- `repository/`: MongoDB data access interfaces
- `service/`: Business logic layer
- `controller/`: REST API endpoints
- `config/`: Security and JWT configuration
- `dto/`: Request/Response objects
- `exception/`: Custom exceptions and global handler
- `util/`: Helper classes (JWT utilities)

---

## Maven Configuration

### Step 1: Create `pom.xml`

Create `pom.xml` in the root directory:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
         https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    
    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.2.0</version>
        <relativePath/>
    </parent>
    
    <groupId>org.example</groupId>
    <artifactId>rideshare</artifactId>
    <version>1.0.0</version>
    <name>RideShare Backend</name>
    <description>Ride Sharing Application Backend with JWT Auth</description>
    
    <properties>
        <java.version>17</java.version>
    </properties>
    
    <dependencies>
        <!-- Spring Boot Web -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        
        <!-- Spring Data MongoDB -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-mongodb</artifactId>
        </dependency>
        
        <!-- Spring Security -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-security</artifactId>
        </dependency>
        
        <!-- Validation -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-validation</artifactId>
        </dependency>
        
        <!-- JWT Dependencies -->
        <dependency>
            <groupId>io.jsonwebtoken</groupId>
            <artifactId>jjwt-api</artifactId>
            <version>0.12.3</version>
        </dependency>
        <dependency>
            <groupId>io.jsonwebtoken</groupId>
            <artifactId>jjwt-impl</artifactId>
            <version>0.12.3</version>
            <scope>runtime</scope>
        </dependency>
        <dependency>
            <groupId>io.jsonwebtoken</groupId>
            <artifactId>jjwt-jackson</artifactId>
            <version>0.12.3</version>
            <scope>runtime</scope>
        </dependency>
        
        <!-- Lombok (Optional but recommended) -->
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
            <optional>true</optional>
        </dependency>
        
        <!-- DevTools -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-devtools</artifactId>
            <scope>runtime</scope>
            <optional>true</optional>
        </dependency>
    </dependencies>
    
    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
                <configuration>
                    <excludes>
                        <exclude>
                            <groupId>org.projectlombok</groupId>
                            <artifactId>lombok</artifactId>
                        </exclude>
                    </excludes>
                </configuration>
            </plugin>
        </plugins>
    </build>
</project>
```

**Key Dependencies Explained:**
- `spring-boot-starter-web`: REST API support
- `spring-boot-starter-data-mongodb`: MongoDB integration
- `spring-boot-starter-security`: Authentication & authorization
- `spring-boot-starter-validation`: Input validation with annotations
- `jjwt-*`: JWT token generation and validation
- `lombok`: Reduces boilerplate code (getters, setters, constructors)

---

## Application Configuration

### Step 2: Create `application.properties`

Location: `src/main/resources/application.properties`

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

**Configuration Explained:**
- `server.port=8081`: Application runs on port 8081
- `spring.data.mongodb.uri`: MongoDB connection string
- `jwt.secret`: Secret key for signing JWT tokens (CHANGE IN PRODUCTION!)
- `jwt.expiration`: Token validity in milliseconds (24 hours = 86400000ms)

---

## Domain Models

### Step 3: Create User Entity

Location: `src/main/java/org/example/rideshare/model/User.java`

```java
package org.example.rideshare.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "users")
public class User implements UserDetails {
    
    @Id
    private String id;
    
    @Indexed(unique = true)
    private String username;
    
    private String password;
    
    private String role; // ROLE_USER or ROLE_DRIVER
    
    // UserDetails interface methods
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singletonList(new SimpleGrantedAuthority(role));
    }
    
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }
    
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }
    
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }
    
    @Override
    public boolean isEnabled() {
        return true;
    }
}
```

**Key Points:**
- `@Document(collection = "users")`: MongoDB collection name
- `@Indexed(unique = true)`: Ensures unique usernames
- `implements UserDetails`: Required for Spring Security integration
- `getAuthorities()`: Returns user's role for authorization

### Step 4: Create Ride Entity

Location: `src/main/java/org/example/rideshare/model/Ride.java`

```java
package org.example.rideshare.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "rides")
public class Ride {
    
    @Id
    private String id;
    
    private String userId;        // Passenger ID
    private String driverId;      // Driver ID (null initially)
    private String pickupLocation;
    private String dropLocation;
    private String status;        // REQUESTED, ACCEPTED, COMPLETED
    private LocalDateTime createdAt;
    
    public Ride(String userId, String pickupLocation, String dropLocation) {
        this.userId = userId;
        this.pickupLocation = pickupLocation;
        this.dropLocation = dropLocation;
        this.status = "REQUESTED";
        this.createdAt = LocalDateTime.now();
    }
}
```

**Key Points:**
- `status`: Tracks ride lifecycle (REQUESTED → ACCEPTED → COMPLETED)
- `driverId`: Initially null, assigned when driver accepts
- `createdAt`: Automatic timestamp on creation

---

## Repository Layer

### Step 5: Create UserRepository

Location: `src/main/java/org/example/rideshare/repository/UserRepository.java`

```java
package org.example.rideshare.repository;

import org.example.rideshare.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByUsername(String username);
}
```

**Why Optional?**
- `Optional<User>` handles cases where user might not exist
- Prevents NullPointerException
- Forces explicit handling of "not found" scenarios

### Step 6: Create RideRepository

Location: `src/main/java/org/example/rideshare/repository/RideRepository.java`

```java
package org.example.rideshare.repository;

import org.example.rideshare.model.Ride;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RideRepository extends MongoRepository<Ride, String> {
    List<Ride> findByUserId(String userId);
    List<Ride> findByStatus(String status);
    List<Ride> findByDriverId(String driverId);
}
```

**Custom Query Methods:**
- Spring Data MongoDB automatically implements these methods
- Method names follow naming convention: `findBy<FieldName>`

---

## DTOs (Data Transfer Objects)

### Step 7: Create Authentication DTOs

**RegisterRequest.java**

Location: `src/main/java/org/example/rideshare/dto/RegisterRequest.java`

```java
package org.example.rideshare.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {
    
    @NotBlank(message = "Username is required")
    @Size(min = 3, message = "Username must be at least 3 characters")
    private String username;
    
    @NotBlank(message = "Password is required")
    @Size(min = 3, message = "Password must be at least 3 characters")
    private String password;
    
    @NotBlank(message = "Role is required")
    private String role; // ROLE_USER or ROLE_DRIVER
}
```

**LoginRequest.java**

Location: `src/main/java/org/example/rideshare/dto/LoginRequest.java`

```java
package org.example.rideshare.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {
    
    @NotBlank(message = "Username is required")
    private String username;
    
    @NotBlank(message = "Password is required")
    private String password;
}
```

**AuthResponse.java**

Location: `src/main/java/org/example/rideshare/dto/AuthResponse.java`

```java
package org.example.rideshare.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private String username;
    private String role;
}
```

### Step 8: Create Ride DTOs

**CreateRideRequest.java**

Location: `src/main/java/org/example/rideshare/dto/CreateRideRequest.java`

```java
package org.example.rideshare.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateRideRequest {
    
    @NotBlank(message = "Pickup location is required")
    private String pickupLocation;
    
    @NotBlank(message = "Drop location is required")
    private String dropLocation;
}
```

**RideResponse.java**

Location: `src/main/java/org/example/rideshare/dto/RideResponse.java`

```java
package org.example.rideshare.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.rideshare.model.Ride;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RideResponse {
    private String id;
    private String userId;
    private String driverId;
    private String pickupLocation;
    private String dropLocation;
    private String status;
    private LocalDateTime createdAt;
    
    public static RideResponse fromRide(Ride ride) {
        return new RideResponse(
            ride.getId(),
            ride.getUserId(),
            ride.getDriverId(),
            ride.getPickupLocation(),
            ride.getDropLocation(),
            ride.getStatus(),
            ride.getCreatedAt()
        );
    }
}
```

**Why DTOs?**
- Separate API contracts from database entities
- Control what data is exposed to clients
- Add validation without polluting domain models
- Enable API versioning

---

## Exception Handling

### Step 9: Create Custom Exceptions

**NotFoundException.java**

Location: `src/main/java/org/example/rideshare/exception/NotFoundException.java`

```java
package org.example.rideshare.exception;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}
```

**BadRequestException.java**

Location: `src/main/java/org/example/rideshare/exception/BadRequestException.java`

```java
package org.example.rideshare.exception;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}
```

**UnauthorizedException.java**

Location: `src/main/java/org/example/rideshare/exception/UnauthorizedException.java`

```java
package org.example.rideshare.exception;

public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException(String message) {
        super(message);
    }
}
```

### Step 10: Create Error Response DTO

**ErrorResponse.java**

Location: `src/main/java/org/example/rideshare/dto/ErrorResponse.java`

```java
package org.example.rideshare.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {
    private String error;
    private String message;
    private LocalDateTime timestamp;
    
    public ErrorResponse(String error, String message) {
        this.error = error;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }
}
```

### Step 11: Create Global Exception Handler

Location: `src/main/java/org/example/rideshare/exception/GlobalExceptionHandler.java`

```java
package org.example.rideshare.exception;

import org.example.rideshare.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFoundException(NotFoundException ex) {
        ErrorResponse error = new ErrorResponse("NOT_FOUND", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
    
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorResponse> handleBadRequestException(BadRequestException ex) {
        ErrorResponse error = new ErrorResponse("BAD_REQUEST", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
    
    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ErrorResponse> handleUnauthorizedException(UnauthorizedException ex) {
        ErrorResponse error = new ErrorResponse("UNAUTHORIZED", ex.getMessage());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        
        ErrorResponse error = new ErrorResponse("VALIDATION_ERROR", errors.toString());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        ErrorResponse error = new ErrorResponse("INTERNAL_ERROR", ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
```

**How It Works:**
- `@RestControllerAdvice`: Global exception handler for all controllers
- Each `@ExceptionHandler` catches specific exception types
- Returns consistent `ErrorResponse` format
- Validation errors are automatically caught and formatted

---

## JWT Utility

### Step 12: Create JWT Utility Class

Location: `src/main/java/org/example/rideshare/util/JwtUtil.java`

```java
package org.example.rideshare.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtUtil {
    
    @Value("${jwt.secret}")
    private String secret;
    
    @Value("${jwt.expiration}")
    private Long expiration;
    
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }
    
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }
    
    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }
    
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }
    
    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
    
    private Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }
    
    public String generateToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", userDetails.getAuthorities().iterator().next().getAuthority());
        return createToken(claims, userDetails.getUsername());
    }
    
    private String createToken(Map<String, Object> claims, String subject) {
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }
    
    public Boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }
}
```

**JWT Flow:**
1. **Generate Token**: `generateToken()` creates JWT with username and role
2. **Extract Claims**: `extractUsername()` parses token to get user info
3. **Validate Token**: `validateToken()` checks signature and expiration
4. **Signing**: Uses HMAC-SHA256 algorithm with secret key

---

## Security Configuration

### Step 13: Create UserDetailsService Implementation

Location: `src/main/java/org/example/rideshare/service/UserDetailsServiceImpl.java`

```java
package org.example.rideshare.service;

import lombok.RequiredArgsConstructor;
import org.example.rideshare.exception.NotFoundException;
import org.example.rideshare.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {
    
    private final UserRepository userRepository;
    
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found: " + username));
    }
}
```

### Step 14: Create JWT Authentication Filter

Location: `src/main/java/org/example/rideshare/config/JwtAuthenticationFilter.java`

```java
package org.example.rideshare.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.example.rideshare.util.JwtUtil;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    
    private final JwtUtil jwtUtil;
    private final UserDetailsService userDetailsService;
    
    @Override
    protected void doFilterInternal(HttpServletRequest request, 
                                    HttpServletResponse response, 
                                    FilterChain filterChain) throws ServletException, IOException {
        
        final String authHeader = request.getHeader("Authorization");
        final String jwt;
        final String username;
        
        // Check if Authorization header exists and starts with "Bearer "
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }
        
        // Extract token
        jwt = authHeader.substring(7);
        username = jwtUtil.extractUsername(jwt);
        
        // Validate token and set authentication
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);
            
            if (jwtUtil.validateToken(jwt, userDetails)) {
                UsernamePasswordAuthenticationToken authToken = 
                    new UsernamePasswordAuthenticationToken(
                        userDetails, 
                        null, 
                        userDetails.getAuthorities()
                    );
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }
        
        filterChain.doFilter(request, response);
    }
}
```

**Filter Flow:**
1. Extract `Authorization: Bearer <token>` header
2. Parse JWT to get username
3. Load user from database
4. Validate token signature and expiration
5. Set authentication in SecurityContext

### Step 15: Create Security Configuration

Location: `src/main/java/org/example/rideshare/config/SecurityConfig.java`

```java
package org.example.rideshare.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {
    
    private final JwtAuthenticationFilter jwtAuthFilter;
    private final UserDetailsService userDetailsService;
    
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(AbstractHttpConfigurer::disable)
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/**").permitAll()
                .anyRequest().authenticated()
            )
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            .authenticationProvider(authenticationProvider())
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
        
        return http.build();
    }
    
    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }
    
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
```

**Security Configuration Explained:**
- `csrf().disable()`: Disable CSRF for stateless API
- `permitAll()` on `/api/auth/**`: Allow registration and login without token
- `authenticated()` on all other endpoints: Require valid JWT
- `SessionCreationPolicy.STATELESS`: No server-side sessions
- `BCryptPasswordEncoder`: Hash passwords with BCrypt

---

## Service Layer

### Step 16: Create AuthService

Location: `src/main/java/org/example/rideshare/service/AuthService.java`

```java
package org.example.rideshare.service;

import lombok.RequiredArgsConstructor;
import org.example.rideshare.dto.AuthResponse;
import org.example.rideshare.dto.LoginRequest;
import org.example.rideshare.dto.RegisterRequest;
import org.example.rideshare.exception.BadRequestException;
import org.example.rideshare.exception.UnauthorizedException;
import org.example.rideshare.model.User;
import org.example.rideshare.repository.UserRepository;
import org.example.rideshare.util.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;
    
    public AuthResponse register(RegisterRequest request) {
        // Validate role
        if (!request.getRole().equals("ROLE_USER") && !request.getRole().equals("ROLE_DRIVER")) {
            throw new BadRequestException("Role must be ROLE_USER or ROLE_DRIVER");
        }
        
        // Check if username already exists
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new BadRequestException("Username already exists");
        }
        
        // Create new user
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        
        userRepository.save(user);
        
        // Generate token
        String token = jwtUtil.generateToken(user);
        
        return new AuthResponse(token, user.getUsername(), user.getRole());
    }
    
    public AuthResponse login(LoginRequest request) {
        try {
            // Authenticate user
            authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    request.getUsername(),
                    request.getPassword()
                )
            );
        } catch (AuthenticationException e) {
            throw new UnauthorizedException("Invalid username or password");
        }
        
        // Load user and generate token
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new UnauthorizedException("User not found"));
        
        String token = jwtUtil.generateToken(user);
        
        return new AuthResponse(token, user.getUsername(), user.getRole());
    }
}
```

**AuthService Logic:**
- **Register**: Validate role, check unique username, hash password, save user, return JWT
- **Login**: Authenticate credentials, generate JWT token
- **Security**: Passwords are never stored in plain text (BCrypt hashing)

### Step 17: Create RideService

Location: `src/main/java/org/example/rideshare/service/RideService.java`

```java
package org.example.rideshare.service;

import lombok.RequiredArgsConstructor;
import org.example.rideshare.dto.CreateRideRequest;
import org.example.rideshare.dto.RideResponse;
import org.example.rideshare.exception.BadRequestException;
import org.example.rideshare.exception.NotFoundException;
import org.example.rideshare.model.Ride;
import org.example.rideshare.model.User;
import org.example.rideshare.repository.RideRepository;
import org.example.rideshare.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RideService {
    
    private final RideRepository rideRepository;
    private final UserRepository userRepository;
    
    public RideResponse createRide(CreateRideRequest request, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found"));
        
        // Ensure user has ROLE_USER
        if (!user.getRole().equals("ROLE_USER")) {
            throw new BadRequestException("Only users with ROLE_USER can request rides");
        }
        
        Ride ride = new Ride(user.getId(), request.getPickupLocation(), request.getDropLocation());
        Ride savedRide = rideRepository.save(ride);
        
        return RideResponse.fromRide(savedRide);
    }
    
    public List<RideResponse> getUserRides(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found"));
        
        return rideRepository.findByUserId(user.getId())
                .stream()
                .map(RideResponse::fromRide)
                .collect(Collectors.toList());
    }
    
    public List<RideResponse> getPendingRides() {
        return rideRepository.findByStatus("REQUESTED")
                .stream()
                .map(RideResponse::fromRide)
                .collect(Collectors.toList());
    }
    
    public RideResponse acceptRide(String rideId, String driverUsername) {
        User driver = userRepository.findByUsername(driverUsername)
                .orElseThrow(() -> new NotFoundException("Driver not found"));
        
        // Ensure user has ROLE_DRIVER
        if (!driver.getRole().equals("ROLE_DRIVER")) {
            throw new BadRequestException("Only drivers can accept rides");
        }
        
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new NotFoundException("Ride not found"));
        
        // Validate ride status
        if (!ride.getStatus().equals("REQUESTED")) {
            throw new BadRequestException("Ride is not in REQUESTED status");
        }
        
        ride.setDriverId(driver.getId());
        ride.setStatus("ACCEPTED");
        
        Ride updatedRide = rideRepository.save(ride);
        return RideResponse.fromRide(updatedRide);
    }
    
    public RideResponse completeRide(String rideId, String username) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new NotFoundException("Ride not found"));
        
        // Validate ride status
        if (!ride.getStatus().equals("ACCEPTED")) {
            throw new BadRequestException("Ride must be in ACCEPTED status to complete");
        }
        
        // Verify user is either passenger or driver
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found"));
        
        if (!ride.getUserId().equals(user.getId()) && !ride.getDriverId().equals(user.getId())) {
            throw new BadRequestException("You are not authorized to complete this ride");
        }
        
        ride.setStatus("COMPLETED");
        Ride updatedRide = rideRepository.save(ride);
        
        return RideResponse.fromRide(updatedRide);
    }
}
```

**RideService Business Logic:**
- **createRide**: Only ROLE_USER can create rides, status = REQUESTED
- **acceptRide**: Only ROLE_DRIVER can accept, validates status = REQUESTED
- **completeRide**: Only passenger or driver can complete, validates status = ACCEPTED
- **Status Transitions**: REQUESTED → ACCEPTED → COMPLETED

---

## Controller Layer

### Step 18: Create AuthController

Location: `src/main/java/org/example/rideshare/controller/AuthController.java`

```java
package org.example.rideshare.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.rideshare.dto.AuthResponse;
import org.example.rideshare.dto.LoginRequest;
import org.example.rideshare.dto.RegisterRequest;
import org.example.rideshare.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    
    private final AuthService authService;
    
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }
    
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
```

### Step 19: Create RideController

Location: `src/main/java/org/example/rideshare/controller/RideController.java`

```java
package org.example.rideshare.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.rideshare.dto.CreateRideRequest;
import org.example.rideshare.dto.RideResponse;
import org.example.rideshare.service.RideService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class RideController {
    
    private final RideService rideService;
    
    @PostMapping("/rides")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public ResponseEntity<RideResponse> createRide(@Valid @RequestBody CreateRideRequest request,
                                                    Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(rideService.createRide(request, username));
    }
    
    @GetMapping("/user/rides")
    public ResponseEntity<List<RideResponse>> getUserRides(Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(rideService.getUserRides(username));
    }
    
    @PostMapping("/rides/{rideId}/complete")
    public ResponseEntity<RideResponse> completeRide(@PathVariable String rideId,
                                                      Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(rideService.completeRide(rideId, username));
    }
}
```

### Step 20: Create DriverController

Location: `src/main/java/org/example/rideshare/controller/DriverController.java`

```java
package org.example.rideshare.controller;

import lombok.RequiredArgsConstructor;
import org.example.rideshare.dto.RideResponse;
import org.example.rideshare.service.RideService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/driver")
@RequiredArgsConstructor
public class DriverController {
    
    private final RideService rideService;
    
    @GetMapping("/rides/requests")
    @PreAuthorize("hasAuthority('ROLE_DRIVER')")
    public ResponseEntity<List<RideResponse>> getPendingRides() {
        return ResponseEntity.ok(rideService.getPendingRides());
    }
    
    @PostMapping("/rides/{rideId}/accept")
    @PreAuthorize("hasAuthority('ROLE_DRIVER')")
    public ResponseEntity<RideResponse> acceptRide(@PathVariable String rideId,
                                                    Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(rideService.acceptRide(rideId, username));
    }
}
```

**Controller Annotations Explained:**
- `@RestController`: Marks class as REST API controller
- `@RequestMapping`: Base URL path
- `@PreAuthorize`: Role-based access control
- `@Valid`: Triggers DTO validation
- `Authentication`: Injected by Spring Security, contains logged-in user info

---

## Main Application Class

### Step 21: Create Main Application

Location: `src/main/java/org/example/rideshare/RideShareApplication.java`

```java
package org.example.rideshare;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RideShareApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(RideShareApplication.class, args);
    }
}
```

---

## Testing the Application

### Step 22: Build and Run

```bash
# Navigate to project directory
cd c:\Users\LENOVO\OneDrive\Desktop\Spring_Boot-RideShare

# Clean and build
mvn clean install

# Run application
mvn spring-boot:run
```

**Expected Output:**
```
Started RideShareApplication in X.XXX seconds
```

### Step 23: Test with CURL Commands

**1. Register a User**
```bash
curl -X POST http://localhost:8081/api/auth/register ^
-H "Content-Type: application/json" ^
-d "{\"username\":\"john\",\"password\":\"pass123\",\"role\":\"ROLE_USER\"}"
```

**Expected Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "username": "john",
  "role": "ROLE_USER"
}
```

**2. Register a Driver**
```bash
curl -X POST http://localhost:8081/api/auth/register ^
-H "Content-Type: application/json" ^
-d "{\"username\":\"driver1\",\"password\":\"pass123\",\"role\":\"ROLE_DRIVER\"}"
```

**3. Login as User**
```bash
curl -X POST http://localhost:8081/api/auth/login ^
-H "Content-Type: application/json" ^
-d "{\"username\":\"john\",\"password\":\"pass123\"}"
```

**Save the token from response!**

**4. Create a Ride (Replace <USER_TOKEN>)**
```bash
curl -X POST http://localhost:8081/api/v1/rides ^
-H "Authorization: Bearer <USER_TOKEN>" ^
-H "Content-Type: application/json" ^
-d "{\"pickupLocation\":\"Koramangala\",\"dropLocation\":\"Indiranagar\"}"
```

**Expected Response:**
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

**5. Login as Driver**
```bash
curl -X POST http://localhost:8081/api/auth/login ^
-H "Content-Type: application/json" ^
-d "{\"username\":\"driver1\",\"password\":\"pass123\"}"
```

**6. View Pending Rides (Replace <DRIVER_TOKEN>)**
```bash
curl -X GET http://localhost:8081/api/v1/driver/rides/requests ^
-H "Authorization: Bearer <DRIVER_TOKEN>"
```

**7. Accept Ride (Replace <RIDE_ID> and <DRIVER_TOKEN>)**
```bash
curl -X POST http://localhost:8081/api/v1/driver/rides/<RIDE_ID>/accept ^
-H "Authorization: Bearer <DRIVER_TOKEN>"
```

**Expected Response:**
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

**8. Complete Ride**
```bash
curl -X POST http://localhost:8081/api/v1/rides/<RIDE_ID>/complete ^
-H "Authorization: Bearer <DRIVER_TOKEN>"
```

**9. Get User's Rides**
```bash
curl -X GET http://localhost:8081/api/v1/user/rides ^
-H "Authorization: Bearer <USER_TOKEN>"
```

### Step 24: Test Validation

**Test Empty Fields (Should Return 400)**
```bash
curl -X POST http://localhost:8081/api/v1/rides ^
-H "Authorization: Bearer <USER_TOKEN>" ^
-H "Content-Type: application/json" ^
-d "{\"pickupLocation\":\"\",\"dropLocation\":\"\"}"
```

**Expected Error:**
```json
{
  "error": "VALIDATION_ERROR",
  "message": "{pickupLocation=Pickup location is required, dropLocation=Drop location is required}",
  "timestamp": "2025-01-20T12:00:00"
}
```

### Step 25: Test Authorization

**Test Missing Token (Should Return 401)**
```bash
curl -X GET http://localhost:8081/api/v1/user/rides
```

**Test Wrong Role (User trying to accept ride, should return 403)**
```bash
curl -X POST http://localhost:8081/api/v1/driver/rides/<RIDE_ID>/accept ^
-H "Authorization: Bearer <USER_TOKEN>"
```

---

## Common Issues & Solutions

### Issue 1: MongoDB Connection Error
**Error:** `MongoSocketOpenException: Exception opening socket`

**Solution:**
- Ensure MongoDB is running: `mongod --dbpath /path/to/data`
- Check connection string in `application.properties`
- Verify port 27017 is not blocked

### Issue 2: JWT Token Invalid
**Error:** `401 Unauthorized`

**Solution:**
- Check token format: `Authorization: Bearer <token>`
- Verify token hasn't expired (24 hours)
- Ensure secret key matches in `application.properties`

### Issue 3: Validation Not Working
**Error:** No validation errors returned

**Solution:**
- Add `@Valid` annotation in controller
- Ensure `spring-boot-starter-validation` dependency exists
- Check DTO has validation annotations

### Issue 4: Role-Based Access Not Working
**Error:** User can access driver endpoints

**Solution:**
- Verify `@EnableMethodSecurity` in SecurityConfig
- Check `@PreAuthorize` annotation on controller methods
- Ensure role is stored as "ROLE_USER" or "ROLE_DRIVER" (with prefix)

### Issue 5: Password Not Hashing
**Error:** Plain text password in database

**Solution:**
- Verify `PasswordEncoder` bean exists in SecurityConfig
- Use `passwordEncoder.encode()` in AuthService
- Never store plain text passwords

---

## 🎯 Submission Checklist

Before submitting, verify:

- ✅ All endpoints work correctly
- ✅ JWT authentication implemented
- ✅ Role-based authorization working
- ✅ Input validation on all DTOs
- ✅ Global exception handling returns proper error responses
- ✅ Passwords are BCrypt encoded
- ✅ MongoDB connection successful
- ✅ Code follows clean architecture (Controller → Service → Repository)
- ✅ README.md with API documentation
- ✅ All CURL commands tested

---

## 📚 Key Concepts Review

### Clean Architecture
```
Controller → Service → Repository → Database
    ↓          ↓           ↓
  DTOs    Business     MongoDB
          Logic
```

### JWT Flow
```
1. User registers/logs in
2. Server generates JWT token
3. Client stores token
4. Client sends token in every request
5. Server validates token
6. Request processed if valid
```

### Status Transitions
```
REQUESTED → ACCEPTED → COMPLETED
    ↓           ↓           ↓
  User      Driver      Both
 creates   accepts    complete
```

### Role-Based Access
```
ROLE_USER:
  - Create rides
  - View own rides
  - Complete rides

ROLE_DRIVER:
  - View pending rides
  - Accept rides
  - Complete rides
```

---

## 🚀 Next Steps (Optional Enhancements)

1. **Add Pagination**: Implement pagination for ride lists
2. **Add Filtering**: Filter rides by date, status, location
3. **Add Ratings**: Allow users to rate drivers
4. **Add Real-time Updates**: Use WebSockets for live ride tracking
5. **Add Payment Integration**: Integrate payment gateway
6. **Add Unit Tests**: Write JUnit tests for services
7. **Add API Documentation**: Use Swagger/OpenAPI
8. **Add Docker Support**: Containerize the application

---

## 📖 Additional Resources

- **Spring Boot Documentation**: https://spring.io/projects/spring-boot
- **Spring Security**: https://spring.io/projects/spring-security
- **MongoDB**: https://www.mongodb.com/docs/
- **JWT**: https://jwt.io/introduction
- **Jakarta Validation**: https://beanvalidation.org/

---

**Good luck with your implementation! 🎉**

If you encounter any issues, refer to the Common Issues section or consult the official documentation.
