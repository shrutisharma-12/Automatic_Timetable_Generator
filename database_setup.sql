-- Create database (run this first as superuser)
CREATE DATABASE timetable_db;

-- Connect to the database
\c timetable_db

-- Tables will be auto-created by Spring Boot JPA with ddl-auto=update
-- But if you want to create them manually, here's the schema:

-- Teachers table
CREATE TABLE IF NOT EXISTS teachers (
    teacher_id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    phone VARCHAR(50)
);

-- Subjects table
CREATE TABLE IF NOT EXISTS subjects (
    subject_id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    code VARCHAR(50),
    hours_per_week INTEGER NOT NULL
);

-- Rooms table
CREATE TABLE IF NOT EXISTS rooms (
    room_id SERIAL PRIMARY KEY,
    name VARCHAR(255) UNIQUE NOT NULL,
    capacity INTEGER,
    type VARCHAR(100)
);

-- Classes table
CREATE TABLE IF NOT EXISTS classes (
    class_id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    section VARCHAR(50),
    student_count INTEGER
);

-- Teacher-Subject junction table (Many-to-Many)
CREATE TABLE IF NOT EXISTS teacher_subjects (
    teacher_id INTEGER REFERENCES teachers(teacher_id) ON DELETE CASCADE,
    subject_id INTEGER REFERENCES subjects(subject_id) ON DELETE CASCADE,
    PRIMARY KEY (teacher_id, subject_id)
);

-- Timetable table
CREATE TABLE IF NOT EXISTS timetable (
    timetable_id SERIAL PRIMARY KEY,
    class_id INTEGER NOT NULL REFERENCES classes(class_id) ON DELETE CASCADE,
    subject_id INTEGER NOT NULL REFERENCES subjects(subject_id),
    teacher_id INTEGER NOT NULL REFERENCES teachers(teacher_id),
    room_id INTEGER NOT NULL REFERENCES rooms(room_id),
    day VARCHAR(20) NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    semester VARCHAR(50),
    year INTEGER,
    UNIQUE(class_id, day, start_time),
    UNIQUE(teacher_id, day, start_time),
    UNIQUE(room_id, day, start_time)
);

-- Create indexes for better query performance
CREATE INDEX idx_timetable_class ON timetable(class_id);
CREATE INDEX idx_timetable_teacher ON timetable(teacher_id);
CREATE INDEX idx_timetable_room ON timetable(room_id);
CREATE INDEX idx_timetable_day ON timetable(day);

-- Insert sample data (optional)

-- Sample Subjects
INSERT INTO subjects (name, code, hours_per_week) VALUES
    ('Mathematics', 'MATH101', 5),
    ('Physics', 'PHYS101', 4),
    ('Chemistry', 'CHEM101', 4),
    ('English', 'ENG101', 3),
    ('History', 'HIST101', 3),
    ('Computer Science', 'CS101', 4);

-- Sample Teachers
INSERT INTO teachers (name, email, phone) VALUES
    ('John Smith', 'john.smith@school.com', '+1234567890'),
    ('Jane Doe', 'jane.doe@school.com', '+1234567891'),
    ('Robert Brown', 'robert.brown@school.com', '+1234567892'),
    ('Emily Davis', 'emily.davis@school.com', '+1234567893');

-- Assign subjects to teachers
INSERT INTO teacher_subjects (teacher_id, subject_id) VALUES
    (1, 1), -- John teaches Math
    (1, 2), -- John teaches Physics
    (2, 3), -- Jane teaches Chemistry
    (2, 4), -- Jane teaches English
    (3, 5), -- Robert teaches History
    (3, 6), -- Robert teaches CS
    (4, 1), -- Emily teaches Math
    (4, 4); -- Emily teaches English

-- Sample Rooms
INSERT INTO rooms (name, capacity, type) VALUES
    ('Room 101', 30, 'Classroom'),
    ('Room 102', 30, 'Classroom'),
    ('Room 103', 35, 'Classroom'),
    ('Lab A', 20, 'Lab'),
    ('Lab B', 20, 'Lab'),
    ('Lecture Hall 1', 100, 'Lecture Hall');

-- Sample Classes
INSERT INTO classes (name, section, student_count) VALUES
    ('Grade 9', 'A', 28),
    ('Grade 9', 'B', 30),
    ('Grade 10', 'A', 27),
    ('Grade 10', 'B', 29);

-- Verify data
SELECT 'Teachers:' as info, COUNT(*) as count FROM teachers
UNION ALL
SELECT 'Subjects:', COUNT(*) FROM subjects
UNION ALL
SELECT 'Rooms:', COUNT(*) FROM rooms
UNION ALL
SELECT 'Classes:', COUNT(*) FROM classes;

-- Display sample data
SELECT 'Sample Teachers and their Subjects:' as info;
SELECT t.name as teacher, STRING_AGG(s.name, ', ') as subjects
FROM teachers t
LEFT JOIN teacher_subjects ts ON t.teacher_id = ts.teacher_id
LEFT JOIN subjects s ON ts.subject_id = s.subject_id
GROUP BY t.teacher_id, t.name;

COMMIT;
