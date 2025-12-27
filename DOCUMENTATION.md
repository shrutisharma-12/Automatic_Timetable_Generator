# 📚 Automatic Timetable Generator - Documentation

## Table of Contents
1. [Project Overview](#project-overview)
2. [System Architecture](#system-architecture)
3. [Features](#features)
4. [API Design](#api-design)
5. [Core Concepts](#core-concepts)
6. [Algorithm & Data Flow](#algorithm--data-flow)
7. [User Flow](#user-flow)
8. [System Design](#system-design)
9. [Technology Stack](#technology-stack)
10. [Setup & Deployment](#setup--deployment)
11. [Extensibility & Customization](#extensibility--customization)
12. [Appendix](#appendix)

---

## 1. Project Overview
Automatic Timetable Generator (ATG) is a full-stack application designed to automate the creation of school/college timetables. It manages teachers, subjects, rooms, and classes, and generates conflict-free schedules based on constraints and requirements.

---

## 2. System Architecture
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

---

## 3. Features
- **Automatic Timetable Generation**: Smart algorithm generates conflict-free schedules.
- **Teacher Management**: Add/edit/delete teachers, assign subjects.
- **Subject Management**: Define subjects with weekly hour requirements.
- **Room Management**: Configure rooms with capacity and type.
- **Class Management**: Create and organize class sections.
- **Manual Adjustments**: Update timetable entries manually.
- **Export Functionality**: Download timetables in PDF or CSV format.
- **Responsive Design**: Works on desktop, tablet, and mobile.
- **Real-time Updates**: Immediate feedback on all operations.

---

## 4. API Design
### RESTful Endpoints
#### Teachers
- `GET /api/teachers` - List all teachers
- `GET /api/teachers/{id}` - Get teacher by ID
- `POST /api/teachers` - Create teacher
- `PUT /api/teachers/{id}` - Update teacher
- `DELETE /api/teachers/{id}` - Delete teacher

#### Subjects
- `GET /api/subjects` - List all subjects
- `GET /api/subjects/{id}` - Get subject by ID
- `POST /api/subjects` - Create subject
- `PUT /api/subjects/{id}` - Update subject
- `DELETE /api/subjects/{id}` - Delete subject

#### Rooms
- `GET /api/rooms` - List all rooms
- `GET /api/rooms/{id}` - Get room by ID
- `POST /api/rooms` - Create room
- `PUT /api/rooms/{id}` - Update room
- `DELETE /api/rooms/{id}` - Delete room

#### Classes
- `GET /api/classes` - List all classes
- `GET /api/classes/{id}` - Get class by ID
- `POST /api/classes` - Create class
- `PUT /api/classes/{id}` - Update class
- `DELETE /api/classes/{id}` - Delete class

#### Timetable
- `POST /api/timetable/generate` - Generate timetable
- `GET /api/timetable?classId=...` - Get timetable for class
- `GET /api/timetable?teacherId=...` - Get timetable for teacher
- `PUT /api/timetable/{id}` - Update timetable entry
- `DELETE /api/timetable/{id}` - Delete timetable entry
- `GET /api/timetable/export/pdf` - Export timetable as PDF
- `GET /api/timetable/export/csv` - Export timetable as CSV

---

## 5. Core Concepts
- **Teacher**: Entity with name, contact, and subject assignments.
- **Subject**: Entity with name, code, and weekly hour requirements.
- **Room**: Entity with name, capacity, and type (Classroom, Lab, Lecture Hall).
- **Class**: Entity with name, section, and student count.
- **Timetable**: Schedule mapping classes, teachers, subjects, rooms, and time slots.
- **Constraints**:
  - No teacher double-booking
  - No room double-booking
  - No class overlapping
  - Subject weekly hour requirements
  - Configurable time slots and working days

---

## 6. Algorithm & Data Flow
### Timetable Generation Algorithm
1. **Input**: List of classes, teachers, subjects, rooms, constraints, and configuration (semester, year, working days).
2. **Process**:
   - For each class, assign subjects based on weekly hour requirements.
   - For each subject, assign available teachers qualified to teach.
   - For each time slot, allocate rooms based on capacity and type.
   - Check for conflicts (teacher, room, class) and resolve using backtracking or greedy assignment.
   - Repeat until all constraints are satisfied or report conflicts.
3. **Output**: Timetable entries for each class and teacher.

### Data Flow
- **Frontend**: User submits data via forms → API calls to backend
- **Backend**: Controllers receive requests → Services process logic → Repositories interact with database
- **Database**: Stores entities and timetable entries
- **Export**: Backend generates PDF/CSV using Apache POI/iText/OpenCSV

---

## 7. User Flow
1. **Login/Access Dashboard**: View system stats and quick start guide.
2. **Add Data**:
   - Subjects → Teachers → Rooms → Classes
3. **Generate Timetable**:
   - Select classes, configure settings, and generate.
4. **View Timetable**:
   - By class or teacher, in grid format.
5. **Export/Download**:
   - PDF or CSV export for sharing/printing.
6. **Manual Adjustments**:
   - Edit timetable entries if needed.

---

## 8. System Design
### Backend
- **Spring Boot**: REST API, service layer, repository layer
- **Spring Data JPA**: ORM for PostgreSQL
- **Validation**: Input validation via annotations
- **Exception Handling**: Global handler for API errors
- **Export Services**: PDF/CSV generation

### Frontend
- **React**: SPA with pages for each resource
- **React Router**: Navigation between pages
- **Axios**: API communication
- **Custom CSS**: Responsive design

### Database
- **PostgreSQL**: Relational schema for teachers, subjects, rooms, classes, timetable
- **DDL Auto**: Tables auto-created by JPA, manual SQL script provided for reference/sample data

---

## 9. Technology Stack
- **Backend**: Java 17, Spring Boot 3.2, Maven, Lombok, PostgreSQL, Apache POI, iText, OpenCSV
- **Frontend**: React 18.2, React Router 6.20, Axios 1.6, CSS3

---

## 10. Setup & Deployment
### Prerequisites
- Java 17+
- Node.js 16+
- PostgreSQL 12+
- Maven 3.6+

### Steps
1. **Database**: Create using `database_setup.sql` or manually.
2. **Backend**:
   - Configure `application.properties` with DB credentials
   - Build: `mvn clean install`
   - Run: `mvn spring-boot:run`
3. **Frontend**:
   - Install: `npm install`
   - Run: `npm start`

---

## 11. Extensibility & Customization
- **Add new constraints**: Extend timetable generation logic
- **Support more export formats**: Add new export services
- **Integrate authentication**: Add user login and roles
- **UI enhancements**: Add charts, analytics, notifications
- **API versioning**: For future compatibility

---

## 12. Appendix
- **Sample Data**: Provided in `database_setup.sql`
- **Quick Start Guide**: See `QUICKSTART.md`
- **API Reference**: See backend `README.md`
- **Frontend Guide**: See frontend `README.md`

---
