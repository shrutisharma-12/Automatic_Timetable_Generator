import React, { useState, useEffect } from 'react';
import { timetableAPI, classAPI } from '../services/api';

function GenerateTimetable() {
  const [classes, setClasses] = useState([]);
  const [formData, setFormData] = useState({
    classIds: [],
    semester: '',
    year: new Date().getFullYear(),
    startTime: '09:00',
    endTime: '17:00',
    periodDuration: 60,
    workingDays: ['Monday', 'Tuesday', 'Wednesday', 'Thursday', 'Friday'],
  });
  const [loading, setLoading] = useState(false);
  const [message, setMessage] = useState({ type: '', text: '' });

  const allDays = ['Monday', 'Tuesday', 'Wednesday', 'Thursday', 'Friday', 'Saturday', 'Sunday'];

  useEffect(() => {
    loadClasses();
  }, []);

  const loadClasses = async () => {
    try {
      const response = await classAPI.getAll();
      setClasses(response.data);
    } catch (error) {
      console.error('Failed to load classes');
    }
  };

  const handleClassToggle = (classId) => {
    setFormData(prev => ({
      ...prev,
      classIds: prev.classIds.includes(classId)
        ? prev.classIds.filter(id => id !== classId)
        : [...prev.classIds, classId]
    }));
  };

  const handleDayToggle = (day) => {
    setFormData(prev => ({
      ...prev,
      workingDays: prev.workingDays.includes(day)
        ? prev.workingDays.filter(d => d !== day)
        : [...prev.workingDays, day]
    }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    
    if (formData.classIds.length === 0) {
      showMessage('error', 'Please select at least one class');
      return;
    }

    if (formData.workingDays.length === 0) {
      showMessage('error', 'Please select at least one working day');
      return;
    }

    setLoading(true);
    try {
      // First, delete existing timetables for selected classes to avoid conflicts
      showMessage('info', 'Clearing existing timetables for selected classes...');
      
      for (const classId of formData.classIds) {
        try {
          await timetableAPI.deleteByClass(classId);
        } catch (deleteError) {
          console.log(`No existing timetable for class ${classId} or already cleared`);
        }
      }

      // Now generate new timetable
      showMessage('info', 'Generating new timetable...');
      const response = await timetableAPI.generate(formData);
      showMessage('success', `Successfully generated ${response.data.length} timetable entries!`);
      
      // Reset form after 2 seconds
      setTimeout(() => {
        window.location.href = '/timetable';
      }, 2000);
    } catch (error) {
      showMessage('error', error.response?.data?.message || 'Failed to generate timetable. Make sure you have added teachers, subjects, and rooms with proper assignments.');
    } finally {
      setLoading(false);
    }
  };

  const showMessage = (type, text) => {
    setMessage({ type, text });
    setTimeout(() => setMessage({ type: '', text: '' }), 5000);
  };

  return (
    <div>
      <div className="card">
        <h2 className="card-title">Generate Timetable</h2>
        
        <div className="alert alert-info" style={{ marginBottom: '20px' }}>
          <strong>Note:</strong> Make sure you have:
          <ul style={{ marginTop: '10px', paddingLeft: '20px' }}>
            <li>Added teachers and assigned subjects to them</li>
            <li>Created subjects with hours per week</li>
            <li>Added rooms</li>
            <li>Created classes</li>
          </ul>
        </div>

        {message.text && (
          <div className={`alert alert-${message.type}`}>
            {message.text}
          </div>
        )}

        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label className="form-label">Select Classes to Generate Timetable *</label>
            <div style={{ border: '1px solid #ddd', padding: '15px', borderRadius: '4px', maxHeight: '200px', overflowY: 'auto' }}>
              {classes.length === 0 ? (
                <p style={{ color: '#999' }}>No classes available. Please add classes first.</p>
              ) : (
                classes.map(classItem => (
                  <div key={classItem.classId} style={{ marginBottom: '8px' }}>
                    <label style={{ display: 'flex', alignItems: 'center', cursor: 'pointer' }}>
                      <input
                        type="checkbox"
                        checked={formData.classIds.includes(classItem.classId)}
                        onChange={() => handleClassToggle(classItem.classId)}
                        style={{ marginRight: '10px' }}
                      />
                      <span>{classItem.name} {classItem.section && `(${classItem.section})`}</span>
                    </label>
                  </div>
                ))
              )}
            </div>
          </div>

          <div className="grid grid-2">
            <div className="form-group">
              <label className="form-label">Semester</label>
              <input
                type="text"
                className="form-input"
                value={formData.semester}
                onChange={(e) => setFormData({ ...formData, semester: e.target.value })}
                placeholder="e.g., Spring 2025"
              />
            </div>

            <div className="form-group">
              <label className="form-label">Year</label>
              <input
                type="number"
                className="form-input"
                value={formData.year}
                onChange={(e) => setFormData({ ...formData, year: parseInt(e.target.value) })}
                min="2020"
                max="2050"
              />
            </div>
          </div>

          <div className="grid grid-3">
            <div className="form-group">
              <label className="form-label">Start Time *</label>
              <input
                type="time"
                className="form-input"
                value={formData.startTime}
                onChange={(e) => setFormData({ ...formData, startTime: e.target.value })}
                required
              />
            </div>

            <div className="form-group">
              <label className="form-label">End Time *</label>
              <input
                type="time"
                className="form-input"
                value={formData.endTime}
                onChange={(e) => setFormData({ ...formData, endTime: e.target.value })}
                required
              />
            </div>

            <div className="form-group">
              <label className="form-label">Period Duration (minutes) *</label>
              <input
                type="number"
                className="form-input"
                value={formData.periodDuration}
                onChange={(e) => setFormData({ ...formData, periodDuration: parseInt(e.target.value) })}
                min="30"
                max="180"
                step="15"
                required
              />
            </div>
          </div>

          <div className="form-group">
            <label className="form-label">Working Days *</label>
            <div style={{ border: '1px solid #ddd', padding: '15px', borderRadius: '4px', display: 'flex', flexWrap: 'wrap', gap: '15px' }}>
              {allDays.map(day => (
                <label key={day} style={{ display: 'flex', alignItems: 'center', cursor: 'pointer' }}>
                  <input
                    type="checkbox"
                    checked={formData.workingDays.includes(day)}
                    onChange={() => handleDayToggle(day)}
                    style={{ marginRight: '8px' }}
                  />
                  <span>{day}</span>
                </label>
              ))}
            </div>
          </div>

          <div style={{ marginTop: '30px', display: 'flex', gap: '10px' }}>
            <button
              type="submit"
              className="btn btn-primary"
              disabled={loading || classes.length === 0}
            >
              {loading ? '⏳ Generating...' : '🎯 Generate Timetable'}
            </button>
            <button
              type="button"
              className="btn btn-secondary"
              onClick={() => {
                setFormData({
                  classIds: [],
                  semester: '',
                  year: new Date().getFullYear(),
                  startTime: '09:00',
                  endTime: '17:00',
                  periodDuration: 60,
                  workingDays: ['Monday', 'Tuesday', 'Wednesday', 'Thursday', 'Friday'],
                });
              }}
            >
              Reset
            </button>
          </div>
        </form>
      </div>

      <div className="card" style={{ marginTop: '20px' }}>
        <h3 style={{ marginBottom: '15px', color: '#2c3e50' }}>How It Works</h3>
        <ol style={{ lineHeight: '2', color: '#555', paddingLeft: '20px' }}>
          <li>The system analyzes all available teachers, subjects, rooms, and their constraints</li>
          <li>It generates optimal time slots based on your configuration</li>
          <li>For each class and time slot, it assigns:
            <ul style={{ marginTop: '5px' }}>
              <li>A subject that hasn't met its weekly hours requirement</li>
              <li>An available teacher who can teach that subject</li>
              <li>An available room</li>
            </ul>
          </li>
          <li>The algorithm ensures no conflicts (no teacher/room/class double-booking)</li>
          <li>Any existing timetable for selected classes will be replaced</li>
        </ol>
      </div>
    </div>
  );
}

export default GenerateTimetable;
