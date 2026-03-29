# Employee Task Management System

A production-ready Spring Boot backend system for managing employee tasks with role-based access control, PostgreSQL database, and comprehensive REST APIs.

## 🚀 Tech Stack

- **Spring Boot 3.2.5** - Main framework
- **PostgreSQL** - Database
- **Spring Data JPA/Hibernate** - ORM
- **Spring Security** - Authentication & Authorization
- **JWT** - Token-based authentication
- **Maven** - Build tool
- **Java 17** - Programming language

## 📋 Features

### 🔐 Authentication & Authorization
- JWT-based authentication
- Role-based access control (ADMIN/EMPLOYEE)
- Secure password hashing with BCrypt

### 👥 User Management
- Employee registration and management
- Role assignment (Admin/Employee)
- Soft delete functionality

### 📝 Task Management
- Complete CRUD operations for tasks
- Task assignment to employees
- Priority and status management
- Due date tracking with delay detection
- Activity logging for all task operations

### 📊 Dashboard & Analytics
- Task statistics (total, completed, pending, delayed)
- Per-employee task metrics
- Real-time dashboard data

### 🔄 Activity Logging
- Automatic logging of all task operations
- Track task creation, updates, status changes, and deletions
- Employee activity tracking

## 🛠️ Setup Instructions

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher
- PostgreSQL 12 or higher

### Database Setup

1. **Create Database:**
   ```sql
   CREATE DATABASE employee_task_db;
   ```

2. **Update Application Properties:**
   Edit `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/employee_task_db
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

### Running the Application

1. **Clone and Build:**
   ```bash
   git clone <repository-url>
   cd Employee_task_db
   mvn clean install
   ```

2. **Run the Application:**
   ```bash
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8080`

### Default Data

The application automatically initializes with:
- **Admin User:** admin@company.com / admin123
- **Employee Users:** john@company.com / john123, jane@company.com / jane123
- **Default Priorities:** High, Medium, Low
- **Default Statuses:** Pending, In Progress, Completed, Blocked, Delayed
- **Sample Projects and Modules**

## 📚 API Documentation

### Base URL: `http://localhost:8080/api`

### Authentication Endpoints

#### Login
```http
POST /auth/login
Content-Type: application/json

{
  "email": "admin@company.com",
  "password": "admin123"
}
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "email": "admin@company.com",
  "name": "Admin User",
  "role": "ADMIN",
  "employeeId": 1
}
```

### Task Management Endpoints

#### Create Task (Admin Only)
```http
POST /tasks
Authorization: Bearer <token>
Content-Type: application/json

{
  "title": "Implement User Authentication",
  "description": "Add JWT-based authentication to the system",
  "employeeAssignedToId": 2,
  "assignedById": 1,
  "projectId": 1,
  "moduleId": 1,
  "priorityId": 1,
  "statusId": 1,
  "dueDate": "2024-12-31T23:59:59",
  "estimatedHours": 40.0
}
```

#### Get All Tasks
```http
GET /tasks
Authorization: Bearer <token>
```

- **Admin:** Returns all tasks
- **Employee:** Returns only their assigned tasks

#### Get Task by ID
```http
GET /tasks/{id}
Authorization: Bearer <token>
```

#### Update Task
```http
PUT /tasks/{id}
Authorization: Bearer <token>
Content-Type: application/json

{
  "title": "Updated Task Title",
  "description": "Updated description",
  "statusId": 2,
  "actualHours": 35.5,
  "remarks": "Task completed successfully"
}
```

#### Update Task Status
```http
PATCH /tasks/{id}/status?statusId=3
Authorization: Bearer <token>
```

#### Delete Task (Admin Only)
```http
DELETE /tasks/{id}
Authorization: Bearer <token>
```

### Dashboard Endpoints

#### Get Dashboard Statistics
```http
GET /dashboard/stats
Authorization: Bearer <token>
```

**Response:**
```json
{
  "totalTasks": 25,
  "completedTasks": 15,
  "pendingTasks": 8,
  "delayedTasks": 2,
  "employeeStats": [
    {
      "employeeId": 2,
      "employeeName": "John Doe",
      "employeeEmail": "john@company.com",
      "totalTasks": 10,
      "completedTasks": 6,
      "pendingTasks": 3,
      "delayedTasks": 1
    }
  ]
}
```

## 🔒 Role-Based Access Control

### Admin Privileges:
- Create, read, update, delete all tasks
- View all employee activities
- Access all dashboard statistics
- Manage employees and projects

### Employee Privileges:
- View only their assigned tasks
- Update task status, remarks, and actual hours
- View their own dashboard statistics
- Cannot access other employees' tasks

## 📊 Database Schema

### Core Entities:
- **Employee**: User management with roles
- **Project**: Project organization
- **Module**: Project modules
- **Priority**: Task priority levels
- **Status**: Task status tracking
- **Task**: Main task entity with relationships
- **ActivityLog**: Audit trail for all operations

### Key Relationships:
- One Project → Many Modules
- One Module → Many Tasks
- One Employee → Many Tasks (assigned and created)
- Task linked with Priority, Status, Project, Module
- ActivityLog tracks all task actions

## 🧪 Testing

### Running Tests
```bash
mvn test
```

### Sample API Testing with curl

1. **Login as Admin:**
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"admin@company.com","password":"admin123"}'
```

2. **Create a Task:**
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <your-token>" \
  -d '{
    "title":"Test Task",
    "description":"This is a test task",
    "employeeAssignedToId":2,
    "assignedById":1,
    "projectId":1,
    "moduleId":1,
    "priorityId":1,
    "statusId":1
  }'
```

3. **Get Dashboard Stats:**
```bash
curl -X GET http://localhost:8080/api/dashboard/stats \
  -H "Authorization: Bearer <your-token>"
```

## 🔧 Configuration

### Application Properties
Key configuration options in `application.properties`:

```properties
# Database Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/employee_task_db
spring.datasource.username=postgres
spring.datasource.password=postgres

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# JWT Configuration
jwt.secret=mySecretKey123456789012345678901234567890
jwt.expiration=86400000

# Server Configuration
server.port=8080
server.servlet.context-path=/api
```

## 🚀 Production Deployment

### Environment Variables
```bash
DATABASE_URL=jdbc:postgresql://your-host:5432/employee_task_db
DATABASE_USERNAME=your-username
DATABASE_PASSWORD=your-password
JWT_SECRET=your-super-secret-key
JWT_EXPIRATION=86400000
```

### Docker Deployment
```dockerfile
FROM openjdk:17-jdk-slim
COPY target/task-management-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

## 📝 License

This project is licensed under the MIT License.

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📞 Support

For any queries or issues, please create an issue in the repository.
