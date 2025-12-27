# Automatic Timetable Generator - Backend

Spring Boot REST API for automatically generating school/college timetables based on available resources and constraints.

## 🚀 Features

- **Teacher Management**: Add teachers and assign subjects they can teach
- **Subject Management**: Create subjects with required hours per week
- **Room Management**: Add rooms with capacity and type
- **Class Management**: Create class sections or batches
- **Automatic Timetable Generation**: Smart algorithm that:
  - Assigns teachers, subjects, and rooms to time slots
  - Ensures no teacher/room/class conflicts
  - Respects subject hour requirements
  - Handles multiple classes simultaneously
- **Manual Adjustments**: Update timetable entries manually if needed
- **Export Functions**: Download timetables in PDF or CSV format
- **RESTful API**: Well-documented endpoints for all operations

## 🛠️ Technology Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA** (for database operations)
- **PostgreSQL** (database)
- **Maven** (build tool)
- **Lombok** (reduce boilerplate code)
- **iText PDF** (PDF generation)
- **OpenCSV** (CSV export)

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6+
- PostgreSQL 12+
- Your favorite IDE (IntelliJ IDEA, Eclipse, VS Code)

## ⚙️ Setup Instructions

### 1. Database Setup

Create a PostgreSQL database:

```sql
CREATE DATABASE timetable_db;
```

### 2. Configure Database Connection

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/timetable_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

### 3. Build and Run

```bash
# Navigate to backend directory
cd backend

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## 📚 API Documentation

### Teachers API

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/teachers` | Get all teachers |
| GET | `/api/teachers/{id}` | Get teacher by ID |
| POST | `/api/teachers` | Create new teacher |
| PUT | `/api/teachers/{id}` | Update teacher |
| DELETE | `/api/teachers/{id}` | Delete teacher |

**Example Request (POST /api/teachers):**
```json
{
  "name": "John Smith",
  "email": "john.smith@school.com",
  "phone": "+1234567890",
  "subjectIds": [1, 2]
}
```

### Subjects API

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/subjects` | Get all subjects |
| GET | `/api/subjects/{id}` | Get subject by ID |
| POST | `/api/subjects` | Create new subject |
| PUT | `/api/subjects/{id}` | Update subject |
| DELETE | `/api/subjects/{id}` | Delete subject |

**Example Request (POST /api/subjects):**
```json
{
  "name": "Mathematics",
  "code": "MATH101",
  "hoursPerWeek": 5
}
```

### Rooms API

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/rooms` | Get all rooms |
| GET | `/api/rooms/{id}` | Get room by ID |
| POST | `/api/rooms` | Create new room |
| PUT | `/api/rooms/{id}` | Update room |
| DELETE | `/api/rooms/{id}` | Delete room |

### Classes API

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/classes` | Get all classes |
| GET | `/api/classes/{id}` | Get class by ID |
| POST | `/api/classes` | Create new class |
| PUT | `/api/classes/{id}` | Update class |
| DELETE | `/api/classes/{id}` | Delete class |

### Timetable API

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/timetable` | Get all timetable entries |
| GET | `/api/timetable/class/{classId}` | Get timetable for a class |
| GET | `/api/timetable/teacher/{teacherId}` | Get timetable for a teacher |
| POST | `/api/timetable` | Create timetable entry |
| POST | `/api/timetable/generate` | **Generate timetable automatically** |
| PUT | `/api/timetable/{id}` | Update timetable entry |
| DELETE | `/api/timetable/{id}` | Delete timetable entry |

**Example Request (POST /api/timetable/generate):**
```json
{
  "classIds": [1, 2, 3],
  "semester": "Spring 2025",
  "year": 2025,
  "startTime": "09:00",
  "endTime": "17:00",
  "periodDuration": 60,
  "workingDays": ["Monday", "Tuesday", "Wednesday", "Thursday", "Friday"]
}
```

### Export API

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/export/class/{classId}/pdf` | Export class timetable as PDF |
| GET | `/api/export/class/{classId}/csv` | Export class timetable as CSV |
| GET | `/api/export/teacher/{teacherId}/pdf` | Export teacher timetable as PDF |
| GET | `/api/export/teacher/{teacherId}/csv` | Export teacher timetable as CSV |

## 🧠 Timetable Generation Algorithm

The system uses a **constraint-based greedy algorithm**:

1. **Initialize**: Parse time slots based on start time, end time, and period duration
2. **Iterate**: For each class, day, and time slot:
   - Find a subject that hasn't met its weekly hours requirement
   - Find an available teacher who can teach that subject
   - Find an available room
   - Check if the class is available
3. **Validate**: Ensure no conflicts:
   - No teacher in two places at once
   - No room double-booked
   - No class with overlapping sessions
4. **Persist**: Save all generated timetable entries to database

## 🗄️ Database Schema

```sql
-- Main tables
Teachers (teacher_id, name, email, phone)
Subjects (subject_id, name, code, hours_per_week)
Rooms (room_id, name, capacity, type)
Classes (class_id, name, section, student_count)
Timetable (
  timetable_id,
  class_id FK,
  subject_id FK,
  teacher_id FK,
  room_id FK,
  day,
  start_time,
  end_time,
  semester,
  year
)

-- Junction table
Teacher_Subjects (teacher_id, subject_id)
```

## 🔧 Configuration

Key configuration in `application.properties`:

```properties
# Server port
server.port=8080

# JPA settings
spring.jpa.hibernate.ddl-auto=update  # Creates/updates tables automatically
spring.jpa.show-sql=true              # Shows SQL queries in console

# CORS (for frontend)
spring.web.cors.allowed-origins=http://localhost:3000
```

## 🐛 Troubleshooting

**Issue**: Database connection error
- **Solution**: Check PostgreSQL is running and credentials are correct

**Issue**: Port 8080 already in use
- **Solution**: Change port in `application.properties` or stop the other application

**Issue**: Timetable generation fails
- **Solution**: Ensure you have:
  - Teachers with assigned subjects
  - Subjects with valid hours per week
  - Available rooms
  - Classes created

## 📝 Development

### Project Structure
```
backend/
├── src/main/java/com/atg/
│   ├── TimetableGeneratorApplication.java
│   ├── config/         # Configuration classes
│   ├── controller/     # REST controllers
│   ├── dto/            # Data Transfer Objects
│   ├── entity/         # JPA entities
│   ├── exception/      # Custom exceptions
│   ├── repository/     # JPA repositories
│   └── service/        # Business logic
└── src/main/resources/
    └── application.properties
```

### Running Tests
```bash
mvn test
```

### Building JAR
```bash
mvn clean package
java -jar target/timetable-generator-1.0.0.jar
```