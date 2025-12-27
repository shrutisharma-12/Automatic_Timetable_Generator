# Automatic Timetable Generator (ATG)

A comprehensive full-stack application for automatically generating school or college timetables based on available resources and constraints.

## 🎯 Project Overview

This system eliminates the manual effort of creating timetables by automatically scheduling classes, teachers, and rooms while respecting all constraints like teacher availability, room capacity, and subject requirements.

## ✨ Key Features

### Core Features
- ✅ **Automatic Timetable Generation** - Smart algorithm generates conflict-free schedules
- 👨‍🏫 **Teacher Management** - Manage teachers and their subject assignments
- 📚 **Subject Management** - Define subjects with required weekly hours
- 🏢 **Room Management** - Configure rooms with capacity and type
- 🎓 **Class Management** - Create and organize class sections
- 📊 **Export Functionality** - Download timetables in PDF or CSV format
- 🔄 **Manual Adjustments** - Fine-tune generated timetables as needed
- 📱 **Responsive Design** - Works seamlessly on all devices

### Constraints Handled
- ✅ No teacher in two places simultaneously
- ✅ No room double-booking
- ✅ No class overlapping sessions
- ✅ Subject weekly hour requirements met
- ✅ Configurable time slots and working days

## 🏗️ Architecture

```
┌─────────────────────────────────────────────────────┐
│                   Frontend (React)                  │
│  Dashboard | Teachers | Subjects | Rooms | Classes  │
│         Timetable Viewer | Generator                │
└──────────────────┬──────────────────────────────────┘
                   │ HTTP/REST API
                   │
┌──────────────────▼──────────────────────────────────┐
│              Backend (Spring Boot)                  │
│  Controllers → Services → Repositories              │
│  ├─ CRUD Operations                                 │
│  ├─ Timetable Generation Algorithm                  │
│  ├─ Conflict Detection                              │
│  └─ PDF/CSV Export                                  │
└──────────────────┬──────────────────────────────────┘
                   │ JDBC
                   │
┌──────────────────▼──────────────────────────────────┐
│            PostgreSQL Database                      │
│  Teachers | Subjects | Rooms | Classes | Timetable  │
└─────────────────────────────────────────────────────┘
```

## 🛠️ Technology Stack

### Backend
- **Java 17** - Programming language
- **Spring Boot 3.2.0** - Framework
- **Spring Data JPA** - Database operations
- **PostgreSQL** - Relational database
- **Maven** - Build tool
- **Lombok** - Boilerplate reduction
- **iText PDF** - PDF generation
- **OpenCSV** - CSV export

### Frontend
- **React 18.2** - UI framework
- **React Router 6.20** - Navigation
- **Axios 1.6** - HTTP client
- **CSS3** - Styling

## 📋 Prerequisites

- **Java 17+**
- **Node.js 16+** and npm
- **PostgreSQL 12+**
- **Maven 3.6+**

## 🚀 Quick Start

### 1. Database Setup

```sql
-- Create database
CREATE DATABASE timetable_db;

-- Connect and verify
\c timetable_db
```

### 2. Backend Setup

```bash
# Navigate to backend
cd backend

# Update application.properties with your database credentials
# src/main/resources/application.properties

# Build and run
mvn clean install
mvn spring-boot:run
```

Backend will start at: `http://localhost:8080`

### 3. Frontend Setup

```bash
# Navigate to frontend
cd frontend

# Install dependencies
npm install

# Start development server
npm start
```

Frontend will open at: `http://localhost:3000`

## 📖 User Guide

### Step-by-Step Workflow

1. **Dashboard** 📊
   - View system statistics
   - Access quick start guide

2. **Add Subjects** 📚
   - Create subjects (e.g., Mathematics)
   - Set required hours per week (e.g., 5)
   - Assign subject codes (e.g., MATH101)

3. **Add Teachers** 👨‍🏫
   - Add teacher details (name, email, phone)
   - Assign subjects they can teach
   - Multiple subjects per teacher supported

4. **Add Rooms** 🏢
   - Create rooms with names (e.g., Room 101)
   - Set capacity and type (Classroom, Lab, etc.)

5. **Add Classes** 🎓
   - Create class sections (e.g., Grade 10-A)
   - Set student count if needed

6. **Generate Timetable** ⚡
   - Select classes to schedule
   - Configure time slots (start, end, duration)
   - Choose working days
   - Click generate and wait for completion

7. **View & Export** 📄
   - Select class or teacher view
   - See complete timetable in grid format
   - Export as PDF or CSV

## 🔌 API Endpoints

### Base URL: `http://localhost:8080/api`

#### Teachers
- `GET /teachers` - List all teachers
- `POST /teachers` - Create teacher
- `PUT /teachers/{id}` - Update teacher
- `DELETE /teachers/{id}` - Delete teacher

#### Subjects
- `GET /subjects` - List all subjects
- `POST /subjects` - Create subject
- `PUT /subjects/{id}` - Update subject
- `DELETE /subjects/{id}` - Delete subject

#### Rooms
- `GET /rooms` - List all rooms
- `POST /rooms` - Create room
- `PUT /rooms/{id}` - Update room
- `DELETE /rooms/{id}` - Delete room

#### Classes
- `GET /classes` - List all classes
- `POST /classes` - Create class
- `PUT /classes/{id}` - Update class
- `DELETE /classes/{id}` - Delete class

#### Timetable
- `POST /timetable/generate` - **Generate timetable**
- `GET /timetable/class/{id}` - Get class timetable
- `GET /timetable/teacher/{id}` - Get teacher timetable
- `PUT /timetable/{id}` - Update entry
- `DELETE /timetable/{id}` - Delete entry

#### Export
- `GET /export/class/{id}/pdf` - Export class timetable PDF
- `GET /export/class/{id}/csv` - Export class timetable CSV
- `GET /export/teacher/{id}/pdf` - Export teacher timetable PDF
- `GET /export/teacher/{id}/csv` - Export teacher timetable CSV

## 🧠 Timetable Generation Algorithm

### Greedy Constraint-Based Approach

```
1. Parse Configuration
   ├─ Generate time slots (start → end, by duration)
   ├─ Load all resources (teachers, subjects, rooms)
   └─ Initialize empty schedule

2. For Each Class:
   ├─ Track subject hours assigned
   └─ For Each Day:
       └─ For Each Time Slot:
           ├─ Select subject needing hours
           ├─ Find available teacher for subject
           ├─ Find available room
           ├─ Check class availability
           ├─ Validate no conflicts
           └─ Create timetable entry

3. Persist to Database
   └─ Save all generated entries
```

### Conflict Prevention
- **Teacher Check**: Ensure teacher not assigned elsewhere
- **Room Check**: Verify room is free
- **Class Check**: Confirm class has no other session
- **Time Check**: Validate within configured hours

## 📁 Project Structure

```
ATG/
├── backend/
│   ├── src/main/java/com/atg/
│   │   ├── config/              # Configuration
│   │   ├── controller/          # REST endpoints
│   │   ├── dto/                 # Data Transfer Objects
│   │   ├── entity/              # JPA entities
│   │   ├── exception/           # Error handling
│   │   ├── repository/          # Database access
│   │   └── service/             # Business logic
│   ├── src/main/resources/
│   │   └── application.properties
│   ├── pom.xml
│   └── README.md
│
└── frontend/
    ├── public/
    ├── src/
    │   ├── pages/               # React pages
    │   ├── services/            # API integration
    │   ├── App.js
    │   └── index.css
    ├── package.json
    └── README.md
```

## 🗄️ Database Schema

```sql
-- Core Tables
Teachers (teacher_id PK, name, email, phone)
Subjects (subject_id PK, name, code, hours_per_week)
Rooms (room_id PK, name, capacity, type)
Classes (class_id PK, name, section, student_count)

-- Timetable
Timetable (
  timetable_id PK,
  class_id FK → Classes,
  subject_id FK → Subjects,
  teacher_id FK → Teachers,
  room_id FK → Rooms,
  day VARCHAR,
  start_time TIME,
  end_time TIME,
  semester VARCHAR,
  year INTEGER,
  UNIQUE(teacher_id, day, start_time),
  UNIQUE(room_id, day, start_time),
  UNIQUE(class_id, day, start_time)
)

-- Many-to-Many
Teacher_Subjects (teacher_id FK, subject_id FK)
```

## 🎨 Screenshots Descriptions

1. **Dashboard**: Colorful stat cards showing counts, quick start guide
2. **Teachers Page**: Table with add/edit/delete buttons, modal form
3. **Generate Page**: Multi-select checkboxes, time pickers, day selectors
4. **Timetable View**: Grid layout with days as columns, times as rows
5. **Export**: Download buttons for PDF/CSV formats

## ⚙️ Configuration

### Backend (`application.properties`)
```properties
server.port=8080
spring.datasource.url=jdbc:postgresql://localhost:5432/timetable_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update
```

### Frontend (`api.js`)
```javascript
const API_BASE_URL = 'http://localhost:8080/api';
```

## 🐛 Troubleshooting

| Issue | Solution |
|-------|----------|
| Backend won't start | Check PostgreSQL is running, verify credentials |
| CORS errors | Ensure backend allows `http://localhost:3000` |
| Generation fails | Verify all resources exist (teachers with subjects, rooms, classes) |
| Port conflicts | Change port in application.properties or package.json |

## 🚀 Production Deployment

### Backend
```bash
# Build JAR
mvn clean package

# Run
java -jar target/timetable-generator-1.0.0.jar
```

### Frontend
```bash
# Build optimized production version
npm run build

# Deploy 'build' folder to web server
```

## 📊 Sample Data

```sql
-- Insert sample subjects
INSERT INTO subjects (name, code, hours_per_week) VALUES
  ('Mathematics', 'MATH101', 5),
  ('Physics', 'PHYS101', 4),
  ('Chemistry', 'CHEM101', 4);

-- Insert sample rooms
INSERT INTO rooms (name, capacity, type) VALUES
  ('Room 101', 30, 'Classroom'),
  ('Lab A', 20, 'Lab');

-- Insert sample classes
INSERT INTO classes (name, section, student_count) VALUES
  ('Grade 10', 'A', 28),
  ('Grade 10', 'B', 30);
```

📅 **Start Scheduling Smarter Today!**
