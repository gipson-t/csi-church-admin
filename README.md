# 🏛️ CSI Church Administration System - Java Backend

## ✅ Complete Backend Implementation

### 🎯 Features Implemented

- ✅ **JWT Authentication** - Secure token-based auth
- ✅ **API Key Validation** - X-API-KEY header required
- ✅ **Bootstrap Mode** - First Super Admin creation
- ✅ **Role-Based Access** - SUPER_ADMIN > ADMIN > MEMBER
- ✅ **User Management** - CRUD operations (Super Admin only)
- ✅ **Location Management** - Churches, Prayer Houses, Member Homes
- ✅ **Emergency System** - ON/OFF toggle with audit trail
- ✅ **Dashboard Stats** - Aggregated metrics
- ✅ **MySQL Database** - JPA/Hibernate ORM

---

## 🚀 Quick Start Guide

### Prerequisites

```bash
✓ Java 17 or higher
✓ Maven 3.8+
✓ MySQL 8.0+
```

### Step 1: Setup MySQL Database

```sql
-- Create database
CREATE DATABASE csi_church_db;

-- Or database will be auto-created on first run
```

### Step 2: Configure Database

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

### Step 3: Build the Project

```bash
cd backend-java
mvn clean install
```

### Step 4: Run the Application

```bash
mvn spring-boot:run
```

Or run the JAR:

```bash
java -jar target/church-admin-1.0.0.jar
```

✅ **Server will start on:** `http://localhost:8080`

---

## 📡 API Endpoints

### Headers Required

```http
Authorization: Bearer <JWT_TOKEN>
X-API-KEY: CSI-SECURE-API-KEY-2026
Content-Type: application/json
```

### Authentication

#### 1. Check Bootstrap Status

```http
GET /api/auth/bootstrap-status
X-API-KEY: CSI-SECURE-API-KEY-2026
```

#### 2. Create First Super Admin (Bootstrap)

```http
POST /api/auth/bootstrap-superadmin
X-API-KEY: CSI-SECURE-API-KEY-2026

{
  "email": "superadmin@csi.org",
  "password": "SecurePass123!",
  "name": "CSI Super Administrator",
  "phone": "+911234567890",
  "address": "CSI Headquarters",
  "role": "SUPER_ADMIN",
  "bootstrapSecret": "CSI-SUPER-ADMIN-BOOTSTRAP-KEY-2026"
}
```

#### 3. Login

```http
POST /api/auth/login
X-API-KEY: CSI-SECURE-API-KEY-2026

{
  "email": "superadmin@csi.org",
  "password": "SecurePass123!"
}
```

Response:

```json
{
  "success": true,
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "type": "Bearer",
    "user": {
      "id": 1,
      "email": "superadmin@csi.org",
      "name": "CSI Super Administrator",
      "role": "SUPER_ADMIN"
    }
  }
}
```

#### 4. Get Current User

```http
GET /api/auth/me
Authorization: Bearer <TOKEN>
X-API-KEY: CSI-SECURE-API-KEY-2026
```

### User Management (SUPER_ADMIN Only)

#### Create User

```http
POST /api/users
Authorization: Bearer <TOKEN>
X-API-KEY: CSI-SECURE-API-KEY-2026

{
  "email": "admin@csi.org",
  "password": "AdminPass123!",
  "name": "Admin User",
  "phone": "+919876543210",
  "role": "ADMIN"
}
```

#### List All Users

```http
GET /api/users
Authorization: Bearer <TOKEN>
X-API-KEY: CSI-SECURE-API-KEY-2026
```

#### Toggle User Status

```http
POST /api/users/admin@csi.org/toggle-status
Authorization: Bearer <TOKEN>
X-API-KEY: CSI-SECURE-API-KEY-2026
```

### Location Management

#### Create Location

```http
POST /api/locations
Authorization: Bearer <TOKEN>
X-API-KEY: CSI-SECURE-API-KEY-2026

{
  "name": "St. Thomas CSI Church",
  "type": "CHURCH",
  "address": "123 Church Street, Chennai, Tamil Nadu",
  "latitude": 13.0827,
  "longitude": 80.2707,
  "phone": "+914412345678",
  "memberCount": 500
}
```

#### Get All Locations

```http
GET /api/locations
Authorization: Bearer <TOKEN>
X-API-KEY: CSI-SECURE-API-KEY-2026
```

#### Filter by Type

```http
GET /api/locations/by-type/CHURCH
Authorization: Bearer <TOKEN>
X-API-KEY: CSI-SECURE-API-KEY-2026
```

### Emergency System (SUPER_ADMIN Only)

#### Get Emergency Status

```http
GET /api/emergency/status
X-API-KEY: CSI-SECURE-API-KEY-2026
```

#### Toggle Emergency Mode

```http
POST /api/emergency/toggle
Authorization: Bearer <TOKEN>
X-API-KEY: CSI-SECURE-API-KEY-2026

{
  "message": "Emergency activated due to severe weather"
}
```

#### Broadcast Alert

```http
POST /api/emergency/broadcast
Authorization: Bearer <TOKEN>
X-API-KEY: CSI-SECURE-API-KEY-2026

{
  "message": "URGENT: Please evacuate to nearest safe location"
}
```

### Dashboard

#### Get Statistics

```http
GET /api/dashboard/stats
Authorization: Bearer <TOKEN>
X-API-KEY: CSI-SECURE-API-KEY-2026
```

---

## 🗄️ Database Schema

Tables automatically created by Hibernate:

- `users` - User accounts with roles
- `locations` - Church/Prayer House/Member Home locations
- `emergency_status` - Emergency mode audit trail

---

## 🔐 Security Configuration

### Default Credentials (Change in Production!)

- **API Key**: `CSI-SECURE-API-KEY-2026`
- **Bootstrap Secret**: `CSI-SUPER-ADMIN-BOOTSTRAP-KEY-2026`
- **JWT Secret**: Auto-generated (see application.properties)

### Production Checklist

- [ ] Change all secret keys
- [ ] Enable HTTPS/TLS
- [ ] Configure Firebase Admin SDK
- [ ] Set up production MySQL instance
- [ ] Configure CORS for your domain
- [ ] Enable rate limiting
- [ ] Set up monitoring and logging

---

## 🧪 Testing with cURL

### 1. Check if backend is running

```bash
curl http://localhost:8080/api/auth/bootstrap-status \
  -H "X-API-KEY: CSI-SECURE-API-KEY-2026"
```

### 2. Create Super Admin

```bash
curl -X POST http://localhost:8080/api/auth/bootstrap-superadmin \
  -H "Content-Type: application/json" \
  -H "X-API-KEY: CSI-SECURE-API-KEY-2026" \
  -d '{
    "email": "superadmin@csi.org",
    "password": "SecurePass123!",
    "name": "Super Admin",
    "phone": "+911234567890",
    "role": "SUPER_ADMIN",
    "bootstrapSecret": "CSI-SUPER-ADMIN-BOOTSTRAP-KEY-2026"
  }'
```

### 3. Login

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -H "X-API-KEY: CSI-SECURE-API-KEY-2026" \
  -d '{
    "email": "superadmin@csi.org",
    "password": "SecurePass123!"
  }'
```

---

## 📦 Project Structure

```
backend-java/
├── src/main/java/com/csi/admin/
│   ├── CsiChurchAdminApplication.java   # Main application
│   ├── controller/                       # REST controllers
│   │   ├── AuthController.java
│   │   ├── UserController.java
│   │   ├── LocationController.java
│   │   ├── EmergencyController.java
│   │   └── DashboardController.java
│   ├── service/                          # Business logic
│   │   ├── AuthService.java
│   │   ├── UserService.java
│   │   ├── LocationService.java
│   │   ├── EmergencyService.java
│   │   └── CustomUserDetailsService.java
│   ├── repository/                       # Data access
│   │   ├── UserRepository.java
│   │   ├── LocationRepository.java
│   │   └── EmergencyStatusRepository.java
│   ├── model/                            # Entities
│   │   ├── User.java
│   │   ├── Location.java
│   │   └── EmergencyStatus.java
│   ├── dto/                              # Data transfer objects
│   │   ├── LoginRequest.java
│   │   ├── AuthResponse.java
│   │   ├── CreateUserRequest.java
│   │   ├── LocationRequest.java
│   │   └── ApiResponse.java
│   └── security/                         # Security components
│       ├── SecurityConfig.java
│       ├── JwtTokenProvider.java
│       ├── JwtAuthenticationFilter.java
│       └── ApiKeyFilter.java
├── src/main/resources/
│   └── application.properties            # Configuration
└── pom.xml                               # Maven dependencies
```

---

## 🎯 Next Steps

### Backend is 100% Complete! ✅

Now you can:

1. **Test the Backend**

   ```bash
   mvn spring-boot:run
   # Test with Postman or cURL
   ```

2. **Build Android App** (Phase 3)
   - Create Android Studio project
   - Implement MVVM architecture
   - Connect to this backend
   - Add Google Maps
   - Implement Firebase FCM

3. **Deploy Backend**
   - AWS EC2 / GCP Compute / Azure VM
   - Docker container
   - Cloud SQL for MySQL

---

## 🐛 Troubleshooting

### MySQL Connection Error

```
Error: Communications link failure
```

**Solution**: Ensure MySQL is running and credentials are correct in `application.properties`

### Port Already in Use

```
Web server failed to start. Port 8080 was already in use.
```

**Solution**: Kill process on port 8080 or change port in application.properties

### Bootstrap Mode Not Working

**Solution**: Check that no SUPER_ADMIN exists in database. Drop and recreate database if needed.

---

## 📄 License

© 2026 Church of South India. All rights reserved.

---

**Status**: ✅ **BACKEND 100% COMPLETE**
**Framework**: Spring Boot 3.2.1 + Java 17
**Database**: MySQL 8.0
**Security**: JWT + API Key
**Ready for**: Android Integration & Deployment
