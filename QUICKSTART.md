# 🚀 Quick Start Guide - Automatic Timetable Generator

Get your timetable system running in 5 minutes!

## ⚡ Prerequisites Check

```bash
# Check Java version (need 17+)
java -version

# Check Node.js (need 16+)
node -v

# Check PostgreSQL (need 12+)
psql --version

# Check Maven
mvn -v
```

## 📝 Step-by-Step Setup

### 1️⃣ Database Setup (2 minutes)

```bash
# Start PostgreSQL
# On macOS: brew services start postgresql
# On Linux: sudo systemctl start postgresql
# On Windows: Use Services or pgAdmin

# Create database
psql -U postgres
CREATE DATABASE timetable_db;
\q

# OR use the provided SQL script
psql -U postgres -f database_setup.sql
```

### 2️⃣ Backend Setup (2 minutes)

```bash
# Navigate to backend folder
cd backend

# Update database credentials
# Edit: src/main/resources/application.properties
# Change: spring.datasource.username and password

# Run the application
mvn spring-boot:run

# Wait for: "Started TimetableGeneratorApplication"
# Backend is now running on http://localhost:8080
```

**Verify Backend:**
```bash
curl http://localhost:8080/api/teachers
# Should return: []
```

### 3️⃣ Frontend Setup (1 minute)

Open a NEW terminal:

```bash
# Navigate to frontend folder
cd frontend

# Install dependencies (first time only)
npm install

# Start the app
npm start

# Browser opens automatically at http://localhost:3000
```

## 🎯 First Use - Create Sample Data

### Option A: Manual Entry (Recommended for Learning)

1. **Open Browser**: Go to http://localhost:3000

2. **Add Subjects** (Navigate to Subjects page):
   - Mathematics, MATH101, 5 hours/week
   - Physics, PHYS101, 4 hours/week
   - Chemistry, CHEM101, 4 hours/week

3. **Add Teachers** (Navigate to Teachers page):
   - John Smith, john@school.com, select Mathematics & Physics
   - Jane Doe, jane@school.com, select Chemistry

4. **Add Rooms** (Navigate to Rooms page):
   - Room 101, capacity 30, type Classroom
   - Lab A, capacity 20, type Lab

5. **Add Classes** (Navigate to Classes page):
   - Grade 10-A, section A, 28 students
   - Grade 10-B, section B, 30 students

6. **Generate Timetable** (Navigate to Generate page):
   - Select both classes
   - Start: 09:00, End: 17:00
   - Period: 60 minutes
   - Days: Mon-Fri
   - Click "Generate Timetable"

7. **View Results** (Navigate to Timetable page):
   - Select "Class" view
   - Choose "Grade 10-A"
   - Click "View Timetable"
   - Export as PDF or CSV!

### Option B: Use Sample Data (Quick Demo)

The database setup script already includes sample data. Just start generating!

## 🔍 Verify Everything Works

### Test Backend API:

```bash
# Get all teachers
curl http://localhost:8080/api/teachers

# Get all subjects
curl http://localhost:8080/api/subjects

# Get all rooms
curl http://localhost:8080/api/rooms

# Get all classes
curl http://localhost:8080/api/classes
```

### Test Frontend:
- ✅ Dashboard shows stats
- ✅ Can add/edit/delete resources
- ✅ Generate page accepts input
- ✅ Timetable displays correctly
- ✅ Export buttons work

## 🐛 Common Issues & Solutions

### Issue: Backend won't start
```
Error: Could not connect to database
```
**Solution:**
```bash
# Check PostgreSQL is running
ps aux | grep postgres

# Check connection
psql -U postgres -d timetable_db
```

### Issue: Port 8080 already in use
```
Error: Port 8080 is already in use
```
**Solution:**
```bash
# Find and kill the process
lsof -i :8080
kill -9 <PID>

# OR change port in application.properties
server.port=8081
```

### Issue: Frontend shows CORS error
```
Error: CORS policy blocked
```
**Solution:**
- Ensure backend is running on port 8080
- Check `CorsConfig.java` allows `http://localhost:3000`
- Restart backend

### Issue: npm install fails
```
Error: Cannot find module
```
**Solution:**
```bash
# Clear cache and reinstall
rm -rf node_modules package-lock.json
npm cache clean --force
npm install
```

### Issue: Timetable generation fails
```
Error: Failed to generate timetable
```
**Solution:**
- Ensure you have at least:
  - 1 subject with hours > 0
  - 1 teacher assigned to that subject
  - 1 room
  - 1 class
- Check backend console for detailed error

## 📊 Sample API Requests

### Create a Teacher:
```bash
curl -X POST http://localhost:8080/api/teachers \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test Teacher",
    "email": "test@school.com",
    "phone": "+1234567890",
    "subjectIds": [1, 2]
  }'
```

### Generate Timetable:
```bash
curl -X POST http://localhost:8080/api/timetable/generate \
  -H "Content-Type: application/json" \
  -d '{
    "classIds": [1, 2],
    "semester": "Spring 2025",
    "year": 2025,
    "startTime": "09:00",
    "endTime": "17:00",
    "periodDuration": 60,
    "workingDays": ["Monday", "Tuesday", "Wednesday", "Thursday", "Friday"]
  }'
```

## 🎓 Next Steps

1. **Explore the Dashboard**: See system statistics
2. **Add More Data**: Teachers, subjects, rooms, classes
3. **Generate Timetables**: Try different configurations
4. **View & Export**: Check class and teacher timetables
5. **Manual Adjustments**: Edit individual entries if needed

## 📚 Documentation

- **Full README**: `ATG/README.md`
- **Backend Docs**: `ATG/backend/README.md`
- **Frontend Docs**: `ATG/frontend/README.md`
- **API Endpoints**: See Backend README

## 💡 Tips

- **Start Small**: Begin with 2-3 subjects, teachers, and classes
- **Hours Matter**: Subject hours per week should total reasonable class hours
- **Teacher Assignments**: Ensure teachers can teach multiple subjects for flexibility
- **Room Count**: Have enough rooms to avoid conflicts
- **Period Duration**: 45-60 minutes is typical for schools
- **Export Early**: Test PDF/CSV export after first generation

## 🎉 Success Indicators

You're all set when you can:
- ✅ Add teachers, subjects, rooms, and classes
- ✅ Generate timetable without errors
- ✅ View timetable in grid format
- ✅ Export to PDF and CSV
- ✅ Edit timetable entries manually

## 🆘 Need Help?

- Check README files for detailed information
- Review backend console logs for errors
- Check browser console (F12) for frontend issues
- Ensure all services are running
- Verify database has sample data

---

**Happy Scheduling! 🎯📅**

Now go to: http://localhost:3000 and start creating your timetables!
