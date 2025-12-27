import React, { useState, useEffect } from 'react';
import { teacherAPI, subjectAPI, roomAPI, classAPI } from '../services/api';

function Dashboard() {
  const [stats, setStats] = useState({
    teachers: 0,
    subjects: 0,
    rooms: 0,
    classes: 0,
  });
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    loadStats();
  }, []);

  const loadStats = async () => {
    try {
      const [teachers, subjects, rooms, classes] = await Promise.all([
        teacherAPI.getAll(),
        subjectAPI.getAll(),
        roomAPI.getAll(),
        classAPI.getAll(),
      ]);

      setStats({
        teachers: teachers.data.length,
        subjects: subjects.data.length,
        rooms: rooms.data.length,
        classes: classes.data.length,
      });
    } catch (error) {
      console.error('Error loading stats:', error);
    } finally {
      setLoading(false);
    }
  };

  if (loading) {
    return (
      <div className="loading">
        <div className="spinner"></div>
      </div>
    );
  }

  return (
    <div>
      <h1 style={{ marginBottom: '30px', color: '#2c3e50' }}>Dashboard</h1>

      <div className="stats-container">
        <div className="stat-card" style={{ background: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)' }}>
          <div className="stat-value">{stats.teachers}</div>
          <div className="stat-label">Teachers</div>
        </div>
        <div className="stat-card" style={{ background: 'linear-gradient(135deg, #f093fb 0%, #f5576c 100%)' }}>
          <div className="stat-value">{stats.subjects}</div>
          <div className="stat-label">Subjects</div>
        </div>
        <div className="stat-card" style={{ background: 'linear-gradient(135deg, #4facfe 0%, #00f2fe 100%)' }}>
          <div className="stat-value">{stats.rooms}</div>
          <div className="stat-label">Rooms</div>
        </div>
        <div className="stat-card" style={{ background: 'linear-gradient(135deg, #43e97b 0%, #38f9d7 100%)' }}>
          <div className="stat-value">{stats.classes}</div>
          <div className="stat-label">Classes</div>
        </div>
      </div>

      <div className="card">
        <h2 className="card-title">Welcome to Timetable Generator</h2>
        <p style={{ marginTop: '20px', lineHeight: '1.6', color: '#555' }}>
          This system helps you automatically generate school or college timetables based on available resources and constraints.
        </p>
        
        <div style={{ marginTop: '30px' }}>
          <h3 style={{ marginBottom: '15px', color: '#2c3e50' }}>Quick Start Guide:</h3>
          <ol style={{ lineHeight: '2', color: '#555', paddingLeft: '20px' }}>
            <li>Add teachers and assign subjects they can teach</li>
            <li>Add subjects with required hours per week</li>
            <li>Add rooms with capacity and type</li>
            <li>Add classes/sections</li>
            <li>Go to Generate page to create timetable automatically</li>
            <li>View and export timetables in PDF or CSV format</li>
          </ol>
        </div>
      </div>
    </div>
  );
}

export default Dashboard;
