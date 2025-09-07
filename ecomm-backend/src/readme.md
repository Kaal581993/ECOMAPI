# 🛒 Ecomm Backend API

An **enterprise-grade Ecommerce REST API** built with **Spring Boot 3.5.x**, **Java 21**, **Oracle 23ai**, and **Gradle**.  
The project is designed for **scalability, modularity, and observability** with proper logging, DTO mapping, testing, and database migrations.

---

## 🚀 Tech Stack

- **Backend** → Spring Boot 3.5.x (REST, Security, JPA, Validation)
- **Database** → Oracle 23ai (production), H2 (tests)
- **Auth** → JWT (access + refresh tokens)
- **Logging** → Logback (separate daily-rolling log files)
- **Migrations** → Flyway
- **DTO Mapping** → MapStruct
- **Build Tool** → Gradle
- **Testing** → JUnit 5 + SpringBootTest + MockMvc
- **Docs** → Swagger UI

---

## 📂 Project Architecture (Flow Representation)

### 📁 High-Level Structure

```plaintext
Ecomm-Backend
│
├── src/main/java/ecomm_backend/ecomm_backend
│   ├── config         → Security, JWT, Swagger
│   ├── controller     → REST endpoints
│   ├── dto            → Request/Response DTOs
│   ├── entity         → Database models (User, Role, Product, Order, Customer…)
│   ├── exception      → Global & custom exception handlers
│   ├── mapper         → MapStruct mappers (Entity ↔ DTO)
│   ├── repository     → JPA repositories
│   ├── service        → Business logic layer
│   ├── startup        → DataInitializer
│   └── util/logging   → Logger utilities
│
├── src/main/resources
│   ├── application.properties  → App & DB configuration
│   ├── logback-spring.xml      → Logging config (separate files)
│   └── db/migration/           → Flyway SQL migrations + rollback
│
└── src/test/java/ecomm_backend/ecomm_backend
    ├── ApplicationTests.java   → Context load sanity check
    └── integration/            → Auth, User, Product, Order, Payment tests


[Client Request] 
     │
     ▼
[Controller Layer] → REST API (AuthController, ProductController, etc.)
     │
     ▼
[Service Layer] → Business Logic (AuthService, ProductService, OrderService)
     │
     ▼
[Repository Layer] → JPA/Hibernate queries (UserRepository, ProductRepository)
     │
     ▼
[Database] → Oracle 23ai (Production) / H2 (Testing)


L2 DFD:

[Client Request]
       │
       ▼
[Controller Layer] ──> REST Endpoints
  (AuthController, ProductController, OrderController, UserController, etc.)
       │
       ▼
[DTO Layer] ──> Request/Response Payloads
  (LoginRequest, SignupRequest, UserDTO, ProductDTO, OrderDTO, etc.)
       │
       ▼
[Mapper Layer] ──> Converts DTO ↔ Entity
  (UserMapper, ProductMapper, OrderMapper, etc.)
       │
       ▼
[Service Layer] ──> Business Logic
  (AuthService, ProductService, OrderService, CustomerService, etc.)
       │
       ▼
[Repository Layer] ──> JPA/Hibernate Repositories
  (UserRepository, RoleRepository, ProductRepository, OrderRepository, etc.)
       │
       ▼
[Entity Layer] ──> Database Models
  (User, Role, Permission, Product, Order, Customer, etc.)
       │
       ▼
[Database] 
  ├─ Oracle 23ai (Production)
  └─ H2 (Testing)



Class Daigram Structure:

ecomm_backend.ecomm_backend
├── config
│   ├── JwtConfig
│   ├── SecurityConfig ──> uses JwtAuthenticationFilter, CustomUserDetailsService
│   └── SwaggerConfig
│
├── controller
│   ├── AuthController ──> uses AuthService, DTOs (LoginRequest, JwtResponse)
│   ├── ProductController ──> uses ProductService, DTOs (ProductDTO)
│   ├── OrderController ──> uses OrderService, DTOs (OrderDTO, CheckoutRequest)
│   ├── UserController ──> uses UserService, DTOs (UserDTO)
│   └── ... other controllers
│
├── dto
│   ├── auth: LoginRequest, SignupRequest, JwtResponse, RefreshTokenRequest
│   ├── user: UserDTO, UserCreateRequestDTO, UserUpdateRequestDTO, RoleDTO, PermissionDTO
│   ├── product: ProductDTO, SpecHeaderDTO, SpecItemDTO
│   ├── order: OrderDTO, CartDTO, CartItemDTO, ShippingAddressDTO
│   ├── accounting: InvoiceDTO, PaymentDTO, RefundDTO
│   └── customer: CustomerDTO
│
├── entity
│   ├── user: User ──< UserRole >── Role
│   │              └── Permission (via RolePermission)
│   ├── product: Product ──> ProductCategory, ProductSubCategory, SpecHeader, SpecItem
│   ├── order: Order ──> OrderItems, Cart
│   ├── accounting: Invoice ──> Payment
│   └── customer: Customer
│
├── mapper (MapStruct)
│   ├── UserMapper (User ↔ UserDTO)
│   ├── ProductMapper (Product ↔ ProductDTO)
│   ├── OrderMapper (Order ↔ OrderDTO)
│   └── ... other mappers
│
├── repository
│   ├── UserRepository ──> for User entity
│   ├── RoleRepository ──> for Role entity
│   ├── ProductRepository ──> for Product entity
│   ├── OrderRepository ──> for Order entity
│   └── ... other repos
│
├── service
│   ├── AuthService ──> uses UserRepository, RoleRepository, JwtService
│   ├── UserService ──> uses UserRepository, UserMapper
│   ├── ProductService ──> uses ProductRepository, ProductMapper
│   ├── OrderService ──> uses OrderRepository, OrderMapper
│   └── ... other services
│
├── startup
│   └── DataInitializer ──> Seeds default roles, users, products
│
└── util.logging
    ├── ApplicationLogger
    ├── ErrorLogger
    ├── AuditLogger
    ├── DebugLogger
    └── ... other loggers



1. Client → /api/auth/login (username + password)
2. Security Layer → AuthenticationManager + CustomUserDetailsService
3. JwtService → Generates Access Token + Refresh Token
4. Client → Uses Access Token in Authorization Header (Bearer <token>)
5. SecurityConfig → Verifies JWT with JwtAuthenticationFilter



🔒 Security
Spring Security 6 with SecurityFilterChain

JWT Auth (access + refresh tokens)

CustomUserDetailsService resolves users & roles

Role-Based Access Control (RBAC) → ADMIN, CUSTOMER, PRODUCT_MANAGER, etc.

Logs all auth attempts, violations, and token expirations in logs/security/security.log

🗄 Database & Migration
Database → Oracle 23ai

Schema migrations managed by Flyway

Rollback strategy included → Vx__rollback.sql

Run migrations:

bash
Copy code
./gradlew flywayMigrate
Rollback (manual via rollback scripts):

sql
Copy code
-- Example: V2__rollback.sql
DROP TABLE orders;



📜 Logging Strategy
Logs are organized in daily-rolling files under logs/.

___________________________________________________________________________________
| Log Type    | File Path                          | Purpose                      |
├─────────────├────────────────────────────────────├──────────────────────────────|
| Application | `logs/app/app.log`                 | General events               |
| Error       | `logs/error/error.log`             | Exceptions & stack traces    |
| Security    | `logs/security/security.log`       | Login attempts, role changes |
| Audit       | `logs/audit/audit.log`             | Immutable record of actions  |
| Access      | `logs/access/access.log`           | API traffic                  |
| Transaction | `logs/transaction/transaction.log` | Orders & payments            |
| Performance | `logs/performance/performance.log` | API timings, memory, SLA     |
| Debug       | `logs/debug/debug.log`             | Developer tracing            |
| Crash       | `logs/crash/crash.log`             | Fatal errors, dumps          |
| Integration | `logs/integration/integration.log` | External API interactions    |
| System      | `logs/system/system.log`           | Infra/system-level           |
└─────────────────────────────────────────────────────────────────────────────────

level
🧪 Testing Strategy

Unit Tests → lightweight, in-memory H2 DB

Integration Tests (in src/test/java/ecomm_backend/ecomm_backend/integration):

AuthIntegrationTest.java → login, signup, refresh tokens

UserIntegrationTest.java → CRUD for users

ProductIntegrationTest.java → CRUD + search/filter

OrderIntegrationTest.java → order placement & checkout

PaymentIntegrationTest.java → payment + invoice flow

Run tests:

./gradlew clean test

📌 CLI Database Utilities

Run schema initialization (if Flyway disabled):

./gradlew bootRun --args="--cli.db.init=true"


Run custom DB commands:

./gradlew bootRun --args="--cli.db.command=alter-table"


Credentials stored securely in:

# application.properties
spring.datasource.url=jdbc:oracle:thin:@localhost:1521/ecommdb
spring.datasource.username=ecomm_user
spring.datasource.password=StrongPassword123

📈 Future Enhancements

✅ Notification Service (Email/SMS)

✅ Dockerized deployment (docker-compose)

✅ CI/CD (GitHub Actions)

✅ Frontend → React integration

⏳ Distributed Caching (Redis)

⏳ Monitoring & Metrics → Grafana + Prometheus

👤 Author

Viral Prajapati
📅 Started: 2025
⚡ Goal: Enterprise-grade scalable Ecommerce backend

🚀 How to Run
1. Clean & rebuild

./gradlew clean build

2. Run the App:
./gradlew bootRun


3. Verify Swagger

Visit: http://localhost:8080/swagger-ui.html

 SUCCESS! Your API is Ready to Run!
✅ How to Run Your API:
Method 1: Using Maven (Recommended)
cd ecomm-backend
mvn spring-boot:run

bash


Method 2: Using Java JAR
cd ecomm-backend
mvn clean package
java -jar target/ecomm-backend-0.0.1-SNAPSHOT.jar

bash


Method 3: Using IDE
Open the project in your IDE (IntelliJ IDEA, Eclipse, VS Code)
Run EcommBackendApplication.java as a Spring Boot application
🌐 API Access:
Base URL: http://localhost:8080
API Documentation:
Swagger UI: http://localhost:8080/swagger-ui.html
OpenAPI JSON: http://localhost:8080/v3/api-docs
H2 Database Console (Development):
URL: http://localhost:8080/h2-console
JDBC URL: jdbc:oracle:thin:@//localhost:1521/FREEPDB1
Username: ECOM
Password: ECOMPass123
🔧 Configuration:
Database: Oracle 23c (Production)
Host: localhost:1521
Database: FREEPDB1
Schema: ECOM
Security: JWT Authentication
JWT Secret: Configured in application.properties
JWT Expiration: 24 hours (86400000 ms)
Server:
Port: 8080
Profile: dev (development mode)
📊 Database Schema Created:
✅ All tables created successfully:

users, customers, products, product_categories
orders, order_items, payments, invoices
carts, permissions, roles, role_permissions
product_images, product_sub_categories
spec_headers, spec_items, user_roles
✅ All constraints and indexes created
✅ All foreign key relationships established
✅ Sequences created for ID generation

🚀 Your API is Fully Functional!
Available Endpoints:
Products: /api/products
Users: /api/users
Orders: /api/orders
Categories: /api/categories
Authentication: /api/auth/login, /api/auth/register
Features Working:
✅ Database connectivity
✅ JWT authentication
✅ Spring Security
✅ JPA/Hibernate ORM
✅ RESTful API endpoints
✅ Swagger documentation
✅ H2 console for development
🎯 Next Steps:
Test the API using Swagger UI or Postman
Add sample data if needed
Implement additional features as required
Configure production settings when deploying
Your eCommerce API is now running successfully! 🚀


Completed
🔐 Login Credentials & User Management
Since Flyway migrations are disabled in your current setup, the database starts empty with no default users. Here are your options for authentication:

📝 Current Status:
Database: Empty (no users exist)
Authentication: JWT-based with Spring Security
Registration: Available via API endpoints
🚀 How to Create Your First User:
Option 1: Register as Customer
Use the customer registration endpoint:

Endpoint: POST http://localhost:8086/api/customers/register

Request Body:

{
  "firstName": "John",
  "lastName": "Doe", 
  "email": "john.doe@example.com",
  "phoneNumber": "+1234567890",
  "address": "123 Main St, City, State 12345",
  "user": {
    "username": "johndoe",
    "email": "john.doe@example.com",
    "name": "John Doe",
    "password": "yourpassword123"
  }
}

json


Option 2: Create Admin User via Database
If you need admin access, you can create a user directly in the database:

H2 Console: http://localhost:8086/h2-console

JDBC URL: jdbc:oracle:thin:@//localhost:1521/FREEPDB1
Username: ECOM
Password: ECOMPass123
SQL to create admin user:

-- Create admin user
INSERT INTO users (username, email, name, password, enabled, created_by, created_at)
VALUES ('admin', 'admin@example.com', 'System Admin', '$2a$10$encrypted.password.here', 1, 'system', CURRENT_TIMESTAMP);

-- Create admin role
INSERT INTO roles (name, description, created_by, created_at)
VALUES ('ROLE_ADMIN', 'Administrator Role', 'system', CURRENT_TIMESTAMP);

-- Assign role to user
INSERT INTO user_roles (user_id, role_id, created_by, created_at)
SELECT u.id, r.role_id, 'system', CURRENT_TIMESTAMP
FROM users u, roles r 
WHERE u.username = 'admin' AND r.name = 'ROLE_ADMIN';

sql


🔑 Login Process:
Login Endpoint: POST http://localhost:8086/api/auth/login
Request Body:

{
  "usernameOrEmail": "johndoe",
  "password": "yourpassword123"
}

json


Success Response:

{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "user": {
    "id": 1,
    "username": "johndoe",
    "email": "john.doe@example.com",
    "name": "John Doe",
    "roles": ["ROLE_CUSTOMER"]
  }
}

json


🛠️ Quick Setup Commands:
1. Start the Application:
cd ecomm-backend
mvn spring-boot:run

bash


2. Register First User (using curl):
curl -X POST http://localhost:8086/api/customers/register \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "phoneNumber": "+1234567890",
    "user": {
      "username": "johndoe",
      "email": "john.doe@example.com", 
      "name": "John Doe",
      "password": "password123"
    }
  }'

bash


3. Login:
curl -X POST http://localhost:8086/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "usernameOrEmail": "johndoe",
    "password": "password123"
  }'

bash


📋 Available Endpoints After Login:
Protected Endpoints (require JWT token):
GET /api/products - List products
POST /api/products - Create product
GET /api/users - List users (admin only)
POST /api/orders - Create order
GET /api/orders - List user orders
Public Endpoints:
POST /api/customers/register - Register new customer
POST /api/auth/login - User login
🔒 Security Notes:
JWT Expiration: 24 hours (86400000 ms)
Password Encoding: BCrypt (Spring Security default)
Roles: ROLE_CUSTOMER, ROLE_ADMIN
CSRF: Disabled for API endpoints
🎯 Next Steps:
Create your first user using the registration endpoint
Test login with the credentials
Explore the API using Swagger UI: http://localhost:8086/swagger-ui.html
Add more users as needed
Your API is ready for authentication! 🚀


See


