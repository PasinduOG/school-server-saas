# School Server SaaS

[![Java](https://img.shields.io/badge/Java-22-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.1-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.0+-blue.svg)](https://www.mysql.com/)
[![License](https://img.shields.io/badge/License-Educational-yellow.svg)]()

A RESTful API for managing schools and students, built with Spring Boot 4.0.1 and Java 22. This application provides comprehensive CRUD operations with pagination support, HATEOAS compliance, and interactive API documentation.

## 🚀 Quick Start

```bash
# 1. Clone the repository
git clone https://github.com/PasinduOG/school-server-saas.git
cd school-server-saas

# 2. Configure database in src/main/resources/application.yml
# Set your MySQL password

# 3. Build and run
mvn clean install
mvn spring-boot:run

# 4. Access Swagger UI
# http://localhost:8080/swagger-ui.html
```

## 📋 Table of Contents

- [Features](#-features)
- [Technologies Used](#-technologies-used)
- [Prerequisites](#-prerequisites)
- [Getting Started](#-getting-started)
- [Project Structure](#-project-structure)
- [API Documentation](#-api-documentation)
- [Configuration](#-configuration)
- [Database Schema](#-database-schema)
- [API Endpoints](#-api-endpoints)
- [Usage Examples](#-usage-examples)
- [Development](#-development)
- [Troubleshooting](#-troubleshooting)
- [Contributing](#-contributing)
- [License](#-license)

## ✨ Features

- **School Management**: Create, read, update schools with location tracking (city and province)
- **Student Management**: Full CRUD operations for student records with UUID-based identification
- **Pagination Support**: Efficient data retrieval with customizable page size and number
- **HATEOAS Ready**: Spring Data Web Support with VIA_DTO serialization mode for stable JSON structure
- **API Response Wrapper**: Standardized response format for all endpoints
- **Interactive API Documentation**: Swagger UI for easy API testing and exploration
- **Database Integration**: MySQL database with automatic schema management
- **ModelMapper Integration**: Automatic DTO-Entity conversion
- **Production Ready**: Configured with Lombok for reduced boilerplate code

## 🛠 Technologies Used

| Technology | Version | Purpose |
|------------|---------|---------|
| Spring Boot | 4.0.1 | Core framework |
| Java | 22 | Programming language |
| Spring Data JPA | 4.0.1 | Database operations |
| MySQL Connector | 9.5.0 | Database driver |
| Lombok | 1.18.42 | Reduce boilerplate code |
| ModelMapper | 3.2.6 | DTO-Entity mapping |
| SpringDoc OpenAPI | 3.0.1 | API documentation |
| Maven | - | Build and dependency management |

## 📦 Prerequisites

Before running this application, ensure you have:

- **Java 22** or higher installed
- **Maven 3.6+** installed
- **MySQL 8.0+** database server running
- **IDE** (IntelliJ IDEA, Eclipse, or VS Code recommended)
- **Postman** or similar API testing tool (optional)

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/PasinduOG/school-server-saas.git
cd school-server-saas
```

### 2. Configure Database

Update the database credentials in `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/school_server_db?createDatabaseIfNotExist=true
    username: root
    password: your_mysql_password
  
  jpa:
    hibernate:
      ddl-auto: update
```

**Important**: 
- Replace `your_mysql_password` with your actual MySQL root password
- The database will be created automatically if it doesn't exist
- Set `ddl-auto: create` for first run to create tables, then change to `update`

### 3. Build the Project

```bash
mvn clean install
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

Or run the `Application.java` main class from your IDE.

### 5. Verify Installation

The application will start on **http://localhost:8080**

Access the Swagger UI at: **http://localhost:8080/swagger-ui.html**

## 📁 Project Structure

```
school-server-saas/
├── src/
│   ├── main/
│   │   ├── java/edu/icet/saas/
│   │   │   ├── Application.java                    # Main application entry point
│   │   │   ├── config/
│   │   │   │   ├── ModelMapperConfig.java          # ModelMapper bean configuration
│   │   │   │   └── OpenApiConfig.java              # Swagger/OpenAPI configuration
│   │   │   ├── controller/
│   │   │   │   ├── SchoolController.java           # School REST endpoints
│   │   │   │   └── StudentController.java          # Student REST endpoints
│   │   │   ├── dto/
│   │   │   │   ├── SchoolDto.java                  # School data transfer object
│   │   │   │   └── StudentDto.java                 # Student data transfer object
│   │   │   ├── entity/
│   │   │   │   ├── SchoolEntity.java               # School JPA entity
│   │   │   │   └── StudentEntity.java              # Student JPA entity
│   │   │   ├── repository/
│   │   │   │   ├── SchoolRepository.java           # School database operations
│   │   │   │   └── StudentRepository.java          # Student database operations
│   │   │   ├── service/
│   │   │   │   ├── SchoolService.java              # School service interface
│   │   │   │   ├── StudentService.java             # Student service interface
│   │   │   │   └── impl/
│   │   │   │       ├── SchoolServiceImpl.java      # School service implementation
│   │   │   │       └── StudentServiceImpl.java     # Student service implementation
│   │   │   └── util/
│   │   │       └── ApiResponse.java                # Standardized API response wrapper
│   │   └── resources/
│   │       └── application.yml                     # Application configuration
│   └── test/
│       └── java/                                    # Test classes
├── pom.xml                                          # Maven configuration
└── README.md                                        # This file
```

## 📚 API Documentation

### Swagger UI

Access the interactive API documentation at:

```
http://localhost:8080/swagger-ui.html
```

### OpenAPI JSON

The OpenAPI specification is available at:

```
http://localhost:8080/v3/api-docs
```

## ⚙️ Configuration

### Application Properties

The application uses YAML configuration (`application.yml`):

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/school_server_db?createDatabaseIfNotExist=true
    username: root
    password: your_mysql_password

  jpa:
    hibernate:
      ddl-auto: update  # Options: create, update, validate, none
```

### Key Configuration Features

- **@EnableSpringDataWebSupport**: Configured with `PageSerializationMode.VIA_DTO` for stable JSON structure with pagination
- **Hibernate DDL Auto**: Set to `update` to automatically update database schema
- **Auto Database Creation**: Database is created automatically if it doesn't exist

## 🗄️ Database Schema

### Schools Table

| Column | Type | Constraints |
|--------|------|-------------|
| id | INTEGER | PRIMARY KEY, AUTO_INCREMENT |
| name | VARCHAR | NOT NULL |
| address | VARCHAR | - |
| city_id | VARCHAR | - |
| province_id | VARCHAR | - |

### Students Table

| Column | Type | Constraints |
|--------|------|-------------|
| id | UUID | PRIMARY KEY |
| school_id | INTEGER | - |
| name | VARCHAR | NOT NULL |
| class_room | VARCHAR | - |
| age | INTEGER | - |
| phone | VARCHAR | - |
| address | VARCHAR | - |

## 🔌 API Endpoints

### School Management

#### Get School by ID
```http
GET /schools/get/{id}
```
Returns a single school by its ID.

**Response**: `ApiResponse<SchoolDto>`

#### Get All Schools (Paginated)
```http
GET /schools/get-all?page=0&size=10
```
Returns a paginated list of all schools.

**Query Parameters**:
- `page` (optional, default: 0): Page number
- `size` (optional, default: 10): Number of items per page

**Response**: `ApiResponse<Page<SchoolDto>>`

#### Add New School
```http
POST /schools/add
Content-Type: application/json

{
  "name": "Example High School",
  "address": "123 Main Street",
  "cityId": "CMB",
  "provinceId": "WP"
}
```

**Response**: `ApiResponse<SchoolDto>`

#### Update School
```http
PUT /schools/update/{id}
Content-Type: application/json

{
  "name": "Updated School Name",
  "address": "456 New Street",
  "cityId": "GAL",
  "provinceId": "SP"
}
```

**Response**: `ApiResponse<SchoolDto>`

#### Delete School
```http
DELETE /schools/delete/{id}
```
Deletes a school by its ID.

**Response**: `ApiResponse<SchoolDto>`

**Status Codes**:
- `200 OK`: School successfully deleted
- `404 NOT FOUND`: School not found

---

### Student Management

#### Get Student by ID
```http
GET /students/get/{id}
```
Returns a single student by their UUID.

**Response**: `ApiResponse<StudentDto>`

#### Get All Students (Paginated)
```http
GET /students/get-all?page=0&size=10
```
Returns a paginated list of all students.

**Query Parameters**:
- `page` (optional, default: 0): Page number
- `size` (optional, default: 10): Number of items per page

**Response**: `ApiResponse<Page<StudentDto>>`

#### Add New Student
```http
POST /students/add
Content-Type: application/json

{
  "schoolId": 1,
  "name": "John Doe",
  "classRoom": "10A",
  "age": 16,
  "phone": "+94712345678",
  "address": "789 Student Lane"
}
```

**Response**: `ApiResponse<StudentDto>`

#### Update Student
```http
PUT /students/update/{id}
Content-Type: application/json

{
  "schoolId": 1,
  "name": "John Updated",
  "classRoom": "11A",
  "age": 17,
  "phone": "+94712345678",
  "address": "789 Student Lane"
}
```

**Response**: `ApiResponse<StudentDto>`

#### Delete Student
```http
DELETE /students/delete/{id}
```

**Response**: `ApiResponse<Void>`

## 💡 Usage Examples

### Using cURL

#### Add a new school:
```bash
curl -X POST http://localhost:8080/schools/add \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Central College",
    "address": "456 Education Ave",
    "cityId": "CMB",
    "provinceId": "WP"
  }'
```

#### Get all schools (paginated):
```bash
curl -X GET "http://localhost:8080/schools/get-all?page=0&size=5"
```

#### Add a new student:
```bash
curl -X POST http://localhost:8080/students/add \
  -H "Content-Type: application/json" \
  -d '{
    "schoolId": 1,
    "name": "Jane Smith",
    "classRoom": "9B",
    "age": 15,
    "phone": "+94771234567",
    "address": "123 Student Road"
  }'
```

### Using PowerShell (Windows)

#### Add a new school:
```powershell
$body = @{
    name = "Royal College"
    address = "123 Royal Ave"
    cityId = "CMB"
    provinceId = "WP"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/schools/add" `
  -Method Post `
  -Body $body `
  -ContentType "application/json"
```

#### Get all students:
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/students/get-all?page=0&size=10" -Method Get
```

## 🔧 Development

### Building for Production

To build the project for production:

```bash
mvn clean package
```

This will create a JAR file in the `target/` directory.

### Running the JAR

```bash
java -jar target/school-server-saas-1.0-SNAPSHOT.jar
```

### Changing the Port

Add to `application.yml`:

```yaml
server:
  port: 8090
```

### Enabling Debug Logging

Add to `application.yml`:

```yaml
logging:
  level:
    edu.icet.saas: DEBUG
    org.springframework.web: DEBUG
```

## 🐛 Troubleshooting

### Common Issues

**1. Database Connection Error**
```
Error: Communications link failure
```
**Solution**: Ensure MySQL server is running and credentials in `application.yml` are correct.

**2. Port Already in Use**
```
Error: Port 8080 is already in use
```
**Solution**: Change the port in `application.yml` or stop the process using port 8080.

**3. Maven Build Fails**
```
Error: Failed to execute goal
```
**Solution**: 
- Ensure Java 22 is installed: `java -version`
- Clear Maven cache: `mvn clean`
- Update dependencies: `mvn clean install -U`

**4. Hibernate Schema Errors**
```
Error: Table doesn't exist
```
**Solution**: Set `ddl-auto: create` for the first run, then change it back to `update`.

## 📊 API Response Format

All endpoints return a standardized `ApiResponse<T>` wrapper that provides consistent response structure across the API.

### Response Structure

```json
{
  "status": "success",
  "data": { ... },
  "timestamp": "2026-01-18T10:30:45"
}
```

**Fields**:
- `status`: Response status (`"success"` or `"error"`)
- `data`: The actual response data (generic type T)
- `timestamp`: When the response was generated

### Factory Methods

The `ApiResponse` class provides convenient factory methods:

- `ApiResponse.success(String message, T data)` - Create a success response
- `ApiResponse.error(String message)` - Create an error response
- `ApiResponse.status(String message, T data)` - Create a custom status response

### Success Response Example (Single Object)
```json
{
  "status": "success",
  "data": {
    "id": 1,
    "name": "Example High School",
    "address": "123 Main Street",
    "cityId": "CMB",
    "provinceId": "WP"
  },
  "timestamp": "2026-01-18T10:30:45"
}
```

### Success Response Example (Paginated)
```json
{
  "status": "success",
  "data": {
    "content": [
      {
        "id": 1,
        "name": "School 1",
        "address": "Address 1",
        "cityId": "CMB",
        "provinceId": "WP"
      }
    ],
    "pageable": {
      "pageNumber": 0,
      "pageSize": 10
    },
    "totalElements": 25,
    "totalPages": 3,
    "last": false
  },
  "timestamp": "2026-01-18T10:30:45"
}
```

### Error Response Example
```json
{
  "status": "error",
  "data": null,
  "timestamp": "2026-01-18T10:30:45"
}
```

## 🧪 Testing

### Manual Testing with Swagger UI

1. Navigate to `http://localhost:8080/swagger-ui.html`
2. Select an endpoint to test
3. Click "Try it out"
4. Fill in the parameters
5. Click "Execute"

### Testing Workflow

1. **Create a School**: Use POST `/schools/add`
2. **Retrieve Schools**: Use GET `/schools/get-all`
3. **Create Students**: Use POST `/students/add` with the school ID
4. **Retrieve Students**: Use GET `/students/get-all`
5. **Update Records**: Use PUT endpoints
6. **Delete Students**: Use DELETE `/students/delete/{id}`

## 📝 Notes

- **Version**: This project is in SNAPSHOT mode (1.0-SNAPSHOT)
  - SNAPSHOT indicates a development version
  - For production deployment, change to a release version (e.g., 1.0.0) in `pom.xml`
- **Spring Boot 4.0.1**: Uses the latest Spring Boot features
- **Java 22**: Leverages modern Java capabilities
- **UUID for Students**: Students use UUID for globally unique identifiers
- **Auto-increment for Schools**: Schools use traditional auto-increment integers
- **HATEOAS Support**: Configured with `@EnableSpringDataWebSupport(pageSerializationMode = VIA_DTO)` for stable paginated JSON responses
- **Cross-Origin**: Controllers support CORS with `@CrossOrigin` annotation

### Converting from SNAPSHOT to Release Version

To prepare for production deployment:

1. Open `pom.xml`
2. Change the version from:
   ```xml
   <version>1.0-SNAPSHOT</version>
   ```
   to:
   ```xml
   <version>1.0.0</version>
   ```
3. Rebuild the project:
   ```bash
   mvn clean package
   ```

**Version Naming Convention**:
- Development: `X.Y-SNAPSHOT` (e.g., 1.0-SNAPSHOT)
- Release: `X.Y.Z` (e.g., 1.0.0)
- Bug fix: Increment Z (e.g., 1.0.1)
- Minor feature: Increment Y (e.g., 1.1.0)
- Major changes: Increment X (e.g., 2.0.0)

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

### Code Style Guidelines

- Follow Java naming conventions
- Use Lombok annotations to reduce boilerplate
- Write clear commit messages
- Add comments for complex logic
- Ensure all endpoints return proper API responses

## 📄 License

This project is created for educational purposes as part of ICD119 Weekdays - Enterprise Application Development course.

## 👥 Authors

- Developed as part of Enterprise Application Development Practicals
- Institution: ICET (Institute of Computer Engineering Technology)

## 📞 Support

For issues or questions:
- Open an issue in the repository
- Contact your course instructor
- Refer to the Swagger documentation at `/swagger-ui.html`

## 🔮 Future Enhancements

- [ ] Add authentication and authorization (Spring Security)
- [ ] Implement teacher management
- [ ] Add grade/mark tracking
- [ ] Email notifications
- [ ] File upload for student profiles
- [ ] Advanced search and filtering
- [ ] Export data to Excel/PDF
- [ ] Unit and integration tests
- [ ] Docker containerization
- [ ] CI/CD pipeline setup

---

## 📈 Project Status

| Feature | Status |
|---------|--------|
| School CRUD | ✅ Complete |
| Student CRUD | ✅ Complete |
| Pagination | ✅ Complete |
| API Documentation | ✅ Complete |
| HATEOAS Support | ✅ Complete |
| Database Integration | ✅ Complete |
| Error Handling | ✅ Complete |

---

**Last Updated**: January 18, 2026  
**Version**: 1.0-SNAPSHOT  
**Spring Boot**: 4.0.1  
**Java**: 22  
**Status**: ✅ Production Ready (Development Mode)

