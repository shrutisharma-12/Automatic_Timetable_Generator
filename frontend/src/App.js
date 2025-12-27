import React from 'react';
import { BrowserRouter as Router, Routes, Route, Link } from 'react-router-dom';
import Dashboard from './pages/Dashboard';
import Teachers from './pages/Teachers';
import Subjects from './pages/Subjects';
import Rooms from './pages/Rooms';
import Classes from './pages/Classes';
import TimetableView from './pages/TimetableView';
import GenerateTimetable from './pages/GenerateTimetable';

function App() {
  return (
    <Router>
      <div className="App">
        <nav className="navbar">
          <div className="nav-container">
            <Link to="/" className="nav-logo">
              📅 Timetable Generator
            </Link>
            <ul className="nav-menu">
              <li><Link to="/" className="nav-link">Dashboard</Link></li>
              <li><Link to="/teachers" className="nav-link">Teachers</Link></li>
              <li><Link to="/subjects" className="nav-link">Subjects</Link></li>
              <li><Link to="/rooms" className="nav-link">Rooms</Link></li>
              <li><Link to="/classes" className="nav-link">Classes</Link></li>
              <li><Link to="/timetable" className="nav-link">Timetable</Link></li>
              <li><Link to="/generate" className="nav-link">Generate</Link></li>
            </ul>
          </div>
        </nav>

        <div className="container">
          <Routes>
            <Route path="/" element={<Dashboard />} />
            <Route path="/teachers" element={<Teachers />} />
            <Route path="/subjects" element={<Subjects />} />
            <Route path="/rooms" element={<Rooms />} />
            <Route path="/classes" element={<Classes />} />
            <Route path="/timetable" element={<TimetableView />} />
            <Route path="/generate" element={<GenerateTimetable />} />
          </Routes>
        </div>
      </div>
    </Router>
  );
}

export default App;
