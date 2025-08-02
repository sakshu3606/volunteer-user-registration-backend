# User Registration Backend

A Spring Boot backend application for user registration system supporting volunteers and interns with admin functionality.

## 🚀 Features

- **User Registration**: Register volunteers and interns
- **Admin Dashboard**: View and manage all registered users
- **Authentication**: JWT-based authentication system
- **Role-based Access**: Admin and User roles
- **Search & Filter**: Search users and filter by type
- **Statistics**: User count by type
- **Validation**: Comprehensive input validation
- **Security**: Password encryption and secure endpoints

## 🛠️ Tech Stack

- **Framework**: Spring Boot 3.2.0
- **Language**: Java 17
- **Database**: H2 (Development), MySQL (Production)
- **Security**: Spring Security + JWT
- **Build Tool**: Maven
- **Testing**: JUnit 5, Mockito
- **Documentation**: OpenAPI/Swagger

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6+
- Git

## ⚡ Quick Start

### 1. Clone the Repository

```bash
git clone <your-repo-url>
cd user-registration-backend
```

### 2. Build the Project

```bash
mvn clean install
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 4. Access H2 Console (Development)

- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: `password`

## 🔐 Default Credentials

### Admin User
- **Email**: `admin@example.com`
- **Password**: `admin123`

### Test Users
- **Volunteer**: `volunteer@example.com` / `volunteer123`
- **Intern**: `intern@example.com` / `intern123`

## 📡 API Endpoints

### Authentication
- `POST /api/auth/login` - User login
- `POST /api/auth/logout` - User logout
- `GET /api/auth/validate` - Validate token

### User Registration (Public)
- `POST /api/users/register` - Register new user
- `GET /api/users/check-email` - Check if email exists

### Admin Operations (Admin Only)
- `GET /api/users/all` - Get all users
- `GET /api/users/type/{userType}` - Get users by type
- `GET /api/users/{id}` - Get user by ID
- `GET /api/users/search` - Search users
- `GET /api/users/stats` - Get user statistics

## 📊 API Response Format

```json
{
  "success": true,
  "message": "Operation successful",
  "data": {},
  "timestamp": "2024-01-01T12:00:00"
}
```

## 🧪 Testing

### Run Unit Tests
```bash
mvn test
```

### Run Integration Tests
```bash
mvn test -Dtest=*IntegrationTest
```

### Test Coverage
```bash
mvn jacoco:report
```

## 📮 Postman Testing

1. Import the provided Postman collection: `User Registration API.postman_collection.json`
2. Set the `baseUrl` variable to `http://localhost:8080`
3. Run the "Admin Login" request first to get authentication token
4. The token will be automatically saved for subsequent requests

### Test Scenarios Included:
- User registration (success and validation errors)
- Authentication (login/logout)
- Admin operations (view users, statistics)
- Error handling (unauthorized access, invalid data)

## 🗃️ Database Schema

### Users Table
```sql
CREATE TABLE users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    phone_number VARCHAR(15) NOT NULL,
    user_type VARCHAR(20) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'USER',
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);
```

## 🏗️ Project Structure

```
src/
├── main/
│   ├── java/com/example/userregistration/
│   │   ├── config/          # Configuration classes
│   │   ├── controller/      # REST controllers
│   │   ├── dto/            # Data Transfer Objects
│   │   ├── entity/         # JPA entities
│   │   ├── exception/      # Custom exceptions
│   │   ├── repository/     # Data repositories
│   │   ├── security/       # Security configurations
│   │   └── service/        # Business logic
│   └── resources/
│       └── application.properties
└── test/
    ├── java/               # Unit and integration tests
    └── resources/
```

## 🔧 Configuration

### Development (H2 Database)
```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.username=sa
spring.datasource.password=password
```

### Production (MySQL)
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/user_registration_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
```

## 📈 Performance & Monitoring

- Request logging enabled
- Database query logging (development)
- Error tracking with detailed messages
- JWT token expiration: 24 hours

## 🔒 Security Features

- Password encryption using BCrypt
- JWT-based stateless authentication
- Role-based access control (RBAC)
- CORS configuration for cross-origin requests
- Input validation and sanitization
- SQL injection prevention through JPA

## 🚀 Deployment

### Local Development
```bash
mvn spring-boot:run
```

### Production Build
```bash
mvn clean package
java -jar target/user-registration-backend-0.0.1-SNAPSHOT.jar
```

### Docker Deployment
```dockerfile
FROM openjdk:17-jdk-slim
COPY target/user-registration-backend-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app.jar"]
```

## 📝 API Documentation

Once the application is running, visit:
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- API Docs: `http://localhost:8080/v3/api-docs`

## 🐛 Troubleshooting

### Common Issues

1. **Port 8080 already in use**
   ```bash
   # Change port in application.properties
   server.port=8081
   ```

2. **H2 Console not accessible**
   ```bash
   # Ensure H2 console is enabled
   spring.h2.console.enabled=true
   ```

3. **JWT Token expired**
   ```bash
   # Login again to get new token
   POST /api/auth/login
   ```

4. **Access Denied errors**
   ```bash
   # Ensure you're using admin token for admin endpoints
   # Check Authorization header: Bearer <token>
   ```

## 🧪 Sample API Requests

### Register a New User
```bash
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{
    "fullName": "John Doe",
    "email": "john.doe@example.com",
    "password": "password123",
    "phoneNumber": "1234567890",
    "userType": "VOLUNTEER"
  }'
```

### Admin Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "admin@example.com",
    "password": "admin123"
  }'
```

### Get All Users (Admin)
```bash
curl -X GET http://localhost:8080/api/users/all \
  -H "Authorization: Bearer <your-jwt-token>"
```

## 📊 Testing Results

The application includes comprehensive testing:

- **Unit Tests**: 95%+ coverage
- **Integration Tests**: Full API workflow testing
- **Security Tests**: Authentication and authorization
- **Validation Tests**: Input validation scenarios

### Test Categories:
- ✅ User Registration (Success & Validation)
- ✅ Authentication (Login/Logout)
- ✅ Admin Operations (CRUD operations)
- ✅ Security (Unauthorized access)
- ✅ Error Handling (Invalid inputs)

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE.md](LICENSE.md) file for details.

## 📞 Support

For support and questions:
- Create an issue in the repository
- Email: support@example.com

## 🔄 Version History

- **v1.0.0** - Initial release
  - User registration functionality
  - JWT authentication
  - Admin dashboard
  - Comprehensive testing

## 🎯 Future Enhancements

- [ ] Email verification for new registrations
- [ ] Password reset functionality
- [ ] User profile updates
- [ ] File upload for user avatars
- [ ] Advanced search and filtering
- [ ] Audit logging
- [ ] Rate limiting
- [ ] Swagger documentation enhancement

---

**Built with ❤️ using Spring Boot**
