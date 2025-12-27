# Automatic Timetable Generator - Frontend

React-based web interface for managing and generating school/college timetables.

## 🚀 Features

- **Dashboard**: Overview of system statistics
- **Teacher Management**: Add, edit, and delete teachers with subject assignments
- **Subject Management**: Manage subjects with required weekly hours
- **Room Management**: Configure available rooms with capacity
- **Class Management**: Create and manage class sections
- **Timetable Generation**: Interactive form to generate timetables automatically
- **Timetable Viewer**: 
  - View timetables by class or teacher
  - Visual grid layout showing all sessions
  - Export to PDF or CSV
- **Responsive Design**: Works on desktop, tablet, and mobile devices
- **Real-time Updates**: Immediate feedback on all operations

## 🛠️ Technology Stack

- **React 18.2** (with Hooks)
- **React Router DOM 6.20** (for navigation)
- **Axios 1.6** (for API calls)
- **CSS3** (custom styling, no external UI library)

## 📋 Prerequisites

- Node.js 16+ and npm
- Backend API running on `http://localhost:8080`

## ⚙️ Setup Instructions

### 1. Install Dependencies

```bash
# Navigate to frontend directory
cd frontend

# Install dependencies
npm install
```

### 2. Configure API Endpoint (if needed)

Edit `src/services/api.js` to change the backend URL:

```javascript
const API_BASE_URL = 'http://localhost:8080/api';
```

### 3. Run the Application

```bash
npm start
```

The application will open at `http://localhost:3000`

## 📱 User Guide

### Getting Started

1. **Dashboard**: View system statistics and quick start guide
2. **Add Data** in this order:
   - **Subjects**: Create subjects with hours per week (e.g., Mathematics, 5 hours/week)
   - **Teachers**: Add teachers and assign subjects they can teach
   - **Rooms**: Add available rooms
   - **Classes**: Create class sections

### Generate Timetable

1. Navigate to **Generate** page
2. Select classes to generate timetable for
3. Configure settings:
   - Semester and year
   - Start/end time (e.g., 9:00 AM - 5:00 PM)
   - Period duration (e.g., 60 minutes)
   - Working days (select active days)
4. Click **Generate Timetable**
5. Wait for confirmation message

### View Timetable

1. Navigate to **Timetable** page
2. Choose view type: **Class** or **Teacher**
3. Select specific class/teacher from dropdown
4. Click **View Timetable**
5. Timetable displays in a grid format
6. Export to PDF or CSV if needed

## 🎨 Page Overview

### 1. Dashboard (`/`)
- Shows total count of teachers, subjects, rooms, and classes
- Quick start guide
- Colorful stat cards

### 2. Teachers (`/teachers`)
- List of all teachers with contact info
- Add/Edit/Delete teachers
- Assign multiple subjects to teachers
- Subject selection with checkboxes

### 3. Subjects (`/subjects`)
- Manage all subjects
- Set required hours per week
- Optional subject code
- Used in timetable generation

### 4. Rooms (`/rooms`)
- List of available rooms
- Room capacity and type (Classroom, Lab, Lecture Hall)
- Room assignment in timetable

### 5. Classes (`/classes`)
- Manage class sections
- Set student count per class
- Used for timetable organization

### 6. Timetable View (`/timetable`)
- Switch between class and teacher view
- Interactive dropdown selectors
- Grid-based timetable display
- Color-coded entries showing:
  - Subject name
  - Teacher/Class (depending on view)
  - Room assignment
- Export options (PDF/CSV)

### 7. Generate Timetable (`/generate`)
- Multi-class selection
- Time configuration
- Working days selection
- Validation messages
- Success/error handling

## 🎯 API Integration

All API calls are centralized in `src/services/api.js`:

```javascript
// Example usage in components
import { teacherAPI, timetableAPI } from '../services/api';

// Get all teachers
const response = await teacherAPI.getAll();

// Generate timetable
const result = await timetableAPI.generate(formData);

// Export PDF
const pdf = await exportAPI.exportClassPDF(classId);
```

## 🎨 Styling

Custom CSS provides:
- Modern, clean design
- Responsive grid layouts
- Card-based components
- Modal dialogs
- Color-coded alerts
- Smooth animations
- Mobile-friendly interface

### Color Scheme
- Primary: `#3498db` (Blue)
- Success: `#27ae60` (Green)
- Danger: `#e74c3c` (Red)
- Dark: `#2c3e50`
- Light backgrounds with subtle shadows

## 📁 Project Structure

```
frontend/
├── public/
│   └── index.html
├── src/
│   ├── pages/
│   │   ├── Dashboard.js
│   │   ├── Teachers.js
│   │   ├── Subjects.js
│   │   ├── Rooms.js
│   │   ├── Classes.js
│   │   ├── TimetableView.js
│   │   └── GenerateTimetable.js
│   ├── services/
│   │   └── api.js
│   ├── App.js
│   ├── index.js
│   └── index.css
├── package.json
└── README.md
```

## 🔧 Available Scripts

```bash
# Start development server
npm start

# Build for production
npm run build

# Run tests
npm test

# Eject configuration (not recommended)
npm run eject
```

## 🌐 Browser Support

- Chrome (recommended)
- Firefox
- Safari
- Edge
- Opera

## 📱 Responsive Breakpoints

- **Desktop**: > 768px
- **Tablet**: 768px - 480px
- **Mobile**: < 480px

## 🐛 Troubleshooting

**Issue**: Page not loading
- **Solution**: Check if backend is running on port 8080

**Issue**: CORS error
- **Solution**: Ensure backend CORS is configured for `http://localhost:3000`

**Issue**: API calls failing
- **Solution**: Verify network tab in browser DevTools for error details

**Issue**: Timetable not generating
- **Solution**: Ensure you have:
  1. Created subjects with hours per week
  2. Added teachers with subject assignments
  3. Added at least one room
  4. Created at least one class

## 🚀 Production Build

```bash
# Create optimized production build
npm run build

# Build output in 'build' folder
# Deploy to web server (Apache, Nginx, etc.)
```

### Environment Variables

Create `.env` file for production:

```
REACT_APP_API_URL=https://your-api-domain.com/api
```

Then use in code:
```javascript
const API_BASE_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080/api';
```

## 💡 Tips

1. **Data Entry Order**: Always add subjects before teachers, as teachers need subjects to assign
2. **Timetable Regeneration**: Generating a new timetable will **replace** the existing one for selected classes
3. **Export**: Export files are downloaded directly to your browser's download folder
4. **Manual Adjustments**: After generating, you can edit individual timetable entries if needed
5. **Validation**: The system prevents creating conflicts automatically

## 🎓 Usage Examples

### Creating a Complete Setup

1. **Add Subjects**:
   - Mathematics (5 hours/week)
   - Physics (4 hours/week)
   - Chemistry (4 hours/week)
   - English (3 hours/week)

2. **Add Teachers**:
   - John Smith (Mathematics, Physics)
   - Jane Doe (Chemistry, English)

3. **Add Rooms**:
   - Room 101 (Classroom)
   - Lab A (Lab)

4. **Add Classes**:
   - Grade 10-A
   - Grade 10-B

5. **Generate**: Select both classes, set times (9 AM - 3 PM), 60-min periods

## 📄 License

This project is open source and available under the MIT License.

## 👥 Contributing

Contributions welcome! Please submit Pull Requests.

## 📧 Support

For issues, please open a GitHub issue.

---

**Happy Scheduling! 📅✨**
