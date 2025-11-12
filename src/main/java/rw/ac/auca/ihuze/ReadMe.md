# IHUZE Mentorship Platform - Backend API Documentation

**Developer:** Muheto Hodal (ID: 29049)  
**Platform:** Spring Boot Backend API  
**Database:** PostgreSQL

## Table of Contents
1. [Overview](#overview)
2. [Database Schema](#database-schema)
3. [API Endpoints](#api-endpoints)
4. [Authentication & Security](#authentication--security)
5. [Location Management](#location-management)
6. [Testing & Examples](#testing--examples)
7. [Project Structure](#project-structure)
8. [Deployment](#deployment)

## Overview

The IHUZE Mentorship Platform is a comprehensive Spring Boot application that facilitates mentorship connections between mentors and mentees. The system includes user management, authentication, and hierarchical location management based on Rwandan administrative divisions.

## Database Schema

### Core Entities

#### 1. User Entity
```java
@Entity
@Table(name = "users")
public class User extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String firstName;
    private String lastName;
    
    @Column(unique = true)
    private String email;
    
    private String phoneNumber;
    private String password;
    
    @Enumerated(EnumType.STRING)
    private UserRole role;
    
    private Boolean isActive = true;
    private Boolean isEmailVerified = false;
    
    @ManyToOne
    @JoinColumn(name = "village_id")
    private Village village;
}
```

#### 2. Location Hierarchy Entities

##### Province
```sql
CREATE TABLE provinces (
    id BIGSERIAL PRIMARY KEY,
    province_code VARCHAR(10) UNIQUE NOT NULL,
    province_name VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

##### District
```sql
CREATE TABLE districts (
    id BIGSERIAL PRIMARY KEY,
    district_code VARCHAR(10) UNIQUE NOT NULL,
    district_name VARCHAR(255) NOT NULL,
    province_id BIGINT REFERENCES provinces(id),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

##### Sector
```sql
CREATE TABLE sectors (
    id BIGSERIAL PRIMARY KEY,
    sector_code VARCHAR(10) UNIQUE NOT NULL,
    sector_name VARCHAR(255) NOT NULL,
    district_id BIGINT REFERENCES districts(id),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

##### Cell
```sql
CREATE TABLE cells (
    id BIGSERIAL PRIMARY KEY,
    cell_code VARCHAR(10) UNIQUE NOT NULL,
    cell_name VARCHAR(255) NOT NULL,
    sector_id BIGINT REFERENCES sectors(id),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

##### Village
```sql
CREATE TABLE villages (
    id BIGSERIAL PRIMARY KEY,
    village_code VARCHAR(10) UNIQUE NOT NULL,
    village_name VARCHAR(255) NOT NULL,
    cell_id BIGINT REFERENCES cells(id),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

## API Endpoints

### Base URL
```
http://localhost:8080/api
```

### Authentication Endpoints

#### 1. Register User
**POST** `/auth/register`

**Request:**
```json
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "phoneNumber": "0788123456",
  "password": "SecurePassword123",
  "role": "MENTEE",
  "villageId": 1
}
```

**Response:**
```json
{
  "id": 1,
  "firstName": "John",
  "lastName": "Doe",
  "fullName": "John Doe",
  "email": "john.doe@example.com",
  "phoneNumber": "0788123456",
  "role": "MENTEE",
  "isActive": true,
  "isEmailVerified": false,
  "villageName": "Nyabisindu",
  "cellName": "Rukiri I",
  "sectorName": "Remera",
  "districtName": "Gasabo",
  "provinceName": "Kigali",
  "provinceCode": "01"
}
```

#### 2. Login
**POST** `/auth/login`

**Request:**
```json
{
  "email": "john.doe@example.com",
  "password": "SecurePassword123"
}
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "tokenType": "Bearer",
  "expiresIn": 86400,
  "user": {
    "id": 1,
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "role": "MENTEE"
  }
}
```

#### 3. Get Current User
**GET** `/auth/me`  
**Headers:** `Authorization: Bearer {token}`

### User Management Endpoints

#### 4. Get User by ID
**GET** `/users/{id}`  
**Headers:** `Authorization: Bearer {token}`

#### 5. Update User
**PUT** `/users/{id}`  
**Headers:** `Authorization: Bearer {token}`

**Request:**
```json
{
  "firstName": "Jane",
  "lastName": "Doe",
  "phoneNumber": "0788654321",
  "villageId": 2
}
```

#### 6. Change Password
**POST** `/users/{id}/change-password`  
**Headers:** `Authorization: Bearer {token}`  
**Content-Type:** `application/x-www-form-urlencoded`

```
currentPassword=SecurePassword123&newPassword=NewSecurePassword456
```

#### 7. Search Users
**GET** `/users/search?keyword=john`  
**Headers:** `Authorization: Bearer {token}`

#### 8. Get Users by Province
**GET** `/users/province/{provinceCode}`  
**Headers:** `Authorization: Bearer {token}`

#### 9. Get User Statistics (Admin Only)
**GET** `/users/statistics`  
**Headers:** `Authorization: Bearer {admin_token}`

**Response:**
```json
{
  "totalUsers": 150,
  "activeUsers": 142,
  "mentorsCount": 45,
  "menteesCount": 105,
  "verifiedUsers": 130
}
```

### Location Endpoints

#### 10. Get All Provinces
**GET** `/locations/provinces`

#### 11. Get Districts by Province
**GET** `/locations/provinces/{provinceCode}/districts`

#### 12. Get Sectors by District
**GET** `/locations/districts/{districtCode}/sectors`

#### 13. Get Cells by Sector
**GET** `/locations/sectors/{sectorCode}/cells`

#### 14. Get Villages by Cell
**GET** `/locations/cells/{cellCode}/villages`

## Authentication & Security

### JWT Configuration
```properties
# JWT Secret Key (Change in production!)
jwt.secret=your_strong_secret_key_here_at_least_256_bits_long_for_HS256
jwt.expiration=86400000 # 24 hours
```

### Security Configuration
```java
@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers("/api/users/statistics").hasRole("ADMIN")
                .anyRequest().authenticated()
            )
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        
        return http.build();
    }
}
```

## Location Management

### Sample Location Data Insertion
```sql
-- Insert Rwanda Provinces
INSERT INTO provinces (province_code, province_name) VALUES 
('01', 'Kigali'),
('02', 'Southern Province'),
('03', 'Western Province'),
('04', 'Northern Province'),
('05', 'Eastern Province');

-- Insert Districts for Kigali
INSERT INTO districts (district_code, district_name, province_id) VALUES 
('101', 'Gasabo', 1),
('102', 'Kicukiro', 1),
('103', 'Nyarugenge', 1);

-- Insert Sectors for Gasabo
INSERT INTO sectors (sector_code, sector_name, district_id) VALUES 
('10101', 'Remera', 1),
('10102', 'Gisozi', 1),
('10103', 'Kinyinya', 1);

-- Insert Cells for Remera
INSERT INTO cells (cell_code, cell_name, sector_id) VALUES 
('1010101', 'Rukiri I', 1),
('1010102', 'Rukiri II', 1),
('1010103', 'Rukiri III', 1);

-- Insert Villages for Rukiri I
INSERT INTO villages (village_code, village_name, cell_id) VALUES 
('101010101', 'Nyabisindu', 1),
('101010102', 'Gisimenti', 1),
('101010103', 'Kinunga', 1);
```

## Testing & Examples

### Using cURL

#### User Registration
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Alice",
    "lastName": "Uwase",
    "email": "alice.uwase@example.com",
    "phoneNumber": "0788456123",
    "password": "StrongPass123",
    "role": "MENTOR",
    "villageId": 1
  }'
```

#### User Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "alice.uwase@example.com",
    "password": "StrongPass123"
  }'
```

#### Get User Profile (with JWT)
```bash
curl -X GET http://localhost:8080/api/users/1 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN_HERE" \
  -H "Content-Type: application/json"
```

### Using Postman Collection

1. **Import the collection** into Postman
2. **Set up environment variables:**
    - `baseUrl`: `http://localhost:8080`
    - `token`: (auto-set after login)
3. **Test flow:**
    - Register new user
    - Login and save token
    - Access protected endpoints

## Project Structure

```
ihuze-backend/
├── src/main/java/rw/ac/auca/ihuze/
│   ├── config/
│   │   ├── JpaAuditingConfig.java
│   │   ├── SecurityConfig.java
│   │   └── WebConfig.java
│   ├── controller/
│   │   ├── AuthController.java
│   │   ├── UserController.java
│   │   └── LocationController.java
│   ├── dto/
│   │   ├── request/
│   │   │   ├── LoginRequest.java
│   │   │   ├── RegisterRequest.java
│   │   │   ├── UserUpdateRequest.java
│   │   │   └── ChangePasswordRequest.java
│   │   └── response/
│   │       ├── ApiResponse.java
│   │       ├── AuthResponse.java
│   │       ├── UserResponse.java
│   │       └── UserStatistics.java
│   ├── exception/
│   │   ├── GlobalExceptionHandler.java
│   │   ├── ResourceNotFoundException.java
│   │   ├── BadRequestException.java
│   │   └── UnauthorizedException.java
│   ├── model/
│   │   ├── audit/
│   │   │   └── BaseEntity.java
│   │   ├── entity/
│   │   │   ├── User.java
│   │   │   ├── Province.java
│   │   │   ├── District.java
│   │   │   ├── Sector.java
│   │   │   ├── Cell.java
│   │   │   └── Village.java
│   │   └── enums/
│   │       └── UserRole.java
│   ├── repository/
│   │   ├── UserRepository.java
│   │   ├── ProvinceRepository.java
│   │   ├── DistrictRepository.java
│   │   ├── SectorRepository.java
│   │   ├── CellRepository.java
│   │   └── VillageRepository.java
│   ├── security/
│   │   ├── JwtAuthenticationFilter.java
│   │   ├── JwtUtil.java
│   │   └── UserPrincipal.java
│   ├── service/
│   │   ├── UserService.java
│   │   ├── AuthService.java
│   │   ├── LocationService.java
│   │   └── impl/
│   │       ├── UserServiceImpl.java
│   │       ├── AuthServiceImpl.java
│   │       └── LocationServiceImpl.java
│   └── IhuzeApplication.java
├── src/main/resources/
│   ├── application.properties
│   └── data.sql
└── pom.xml
```

## Configuration

### application.properties
```properties
# Server Configuration
server.port=8080
server.servlet.context-path=/

# Database Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/ihuze_db
spring.datasource.username=postgres
spring.datasource.password=your_password

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.properties.hibernate.format_sql=true

# JWT Configuration
jwt.secret=your_strong_secret_key_here_change_in_production
jwt.expiration=86400000

# Logging
logging.level.rw.ac.auca.ihuze=DEBUG
logging.level.org.springframework.security=DEBUG
```

## Build & Deployment

### 1. Prerequisites
- Java 17 or higher
- Maven 3.6+
- PostgreSQL 12+
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

### 2. Build the Application
```bash
mvn clean install
```

### 3. Run the Application
```bash
mvn spring-boot:run
```

### 4. Run with Profile
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

### 5. Create Executable JAR
```bash
mvn clean package
java -jar target/ihuze-0.0.1-SNAPSHOT.jar
```

## Common Issues & Solutions

### Issue 1: Database Connection Failed
**Error:** `Connection to localhost:5432 refused`
**Solution:**
- Ensure PostgreSQL is running
- Check credentials in `application.properties`
- Verify database `ihuze_db` exists

### Issue 2: JWT Token Invalid
**Error:** `SignatureException or MalformedJwtException`
**Solution:**
- Ensure JWT secret is properly set
- Check token expiration
- Verify token format in Authorization header

### Issue 3: Village Not Found
**Error:** `Village with id 1 not found`
**Solution:**
- Run location data insertion SQL script
- Check village IDs in registration requests

### Issue 4: Port Already in Use
**Solution:**
```properties
server.port=8081
```

## Security Best Practices

1. **Change Default JWT Secret** in production
2. **Use Environment Variables** for sensitive data
3. **Enable HTTPS** in production
4. **Implement Rate Limiting** on auth endpoints
5. **Use Strong Password Policies**
6. **Regular Security Updates**

## API Response Standards

### Success Response
```json
{
  "success": true,
  "message": "Operation completed successfully",
  "data": { ... },
  "timestamp": "2024-01-15T10:30:00.000Z"
}
```

### Error Response
```json
{
  "success": false,
  "message": "Error description",
  "error": "ERROR_CODE",
  "timestamp": "2024-01-15T10:30:00.000Z",
  "details": { ... }
}
```

## Next Development Phases

### Phase 2: Mentorship Features
- Mentor-Mentee matching algorithm
- Session scheduling
- Progress tracking
- Review and rating system

### Phase 3: Advanced Features
- Real-time messaging
- File sharing
- Video conferencing integration
- Analytics dashboard

### Phase 4: Mobile App
- React Native mobile application
- Push notifications
- Offline capabilities

## Support & Contact

**Developer:** Muheto Hodal  
**Student ID:** 29049  
**Institution:** African University College of Applied Sciences (AUCA)  
**Email:** mhthodol@gmail.com 
**Project Repository:** https://github.com/Hodal66/ihuze-mentorship-platform/edit/main/README.md

## License

Copyright © 2025 AUCA - IHUZE Mentorship Platform

---

*This documentation is maintained by Muheto Hodal as part of the IHUZE Mentorship Platform development.*