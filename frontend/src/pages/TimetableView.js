import React, { useState, useEffect } from 'react';
import { timetableAPI, classAPI, teacherAPI, exportAPI } from '../services/api';

function TimetableView() {
  const [timetables, setTimetables] = useState([]);
  const [classes, setClasses] = useState([]);
  const [teachers, setTeachers] = useState([]);
  const [viewType, setViewType] = useState('class');
  const [selectedId, setSelectedId] = useState('');
  const [loading, setLoading] = useState(false);
  const [message, setMessage] = useState({ type: '', text: '' });

  const days = ['Monday', 'Tuesday', 'Wednesday', 'Thursday', 'Friday'];

  useEffect(() => {
    loadClasses();
    loadTeachers();
  }, []);

  const loadClasses = async () => {
    try {
      const response = await classAPI.getAll();
      setClasses(response.data);
    } catch (error) {
      console.error('Failed to load classes');
    }
  };

  const loadTeachers = async () => {
    try {
      const response = await teacherAPI.getAll();
      setTeachers(response.data);
    } catch (error) {
      console.error('Failed to load teachers');
    }
  };

  const loadTimetable = async () => {
    if (!selectedId) {
      showMessage('error', 'Please select a class or teacher');
      return;
    }

    setLoading(true);
    try {
      const response = viewType === 'class'
        ? await timetableAPI.getByClass(selectedId)
        : await timetableAPI.getByTeacher(selectedId);
      setTimetables(response.data);
      if (response.data.length === 0) {
        showMessage('info', 'No timetable found. Generate one first!');
      }
    } catch (error) {
      showMessage('error', 'Failed to load timetable');
    } finally {
      setLoading(false);
    }
  };

  const handleExportPDF = async () => {
    if (!selectedId) return;
    try {
      const response = viewType === 'class'
        ? await exportAPI.exportClassPDF(selectedId)
        : await exportAPI.exportTeacherPDF(selectedId);
      
      const blob = new Blob([response.data], { type: 'application/pdf' });
      const url = window.URL.createObjectURL(blob);
      const link = document.createElement('a');
      link.href = url;
      link.download = `timetable_${viewType}_${selectedId}.pdf`;
      link.click();
      showMessage('success', 'PDF exported successfully');
    } catch (error) {
      showMessage('error', 'Failed to export PDF');
    }
  };

  const handleExportCSV = async () => {
    if (!selectedId) return;
    try {
      const response = viewType === 'class'
        ? await exportAPI.exportClassCSV(selectedId)
        : await exportAPI.exportTeacherCSV(selectedId);
      
      const blob = new Blob([response.data], { type: 'text/csv' });
      const url = window.URL.createObjectURL(blob);
      const link = document.createElement('a');
      link.href = url;
      link.download = `timetable_${viewType}_${selectedId}.csv`;
      link.click();
      showMessage('success', 'CSV exported successfully');
    } catch (error) {
      showMessage('error', 'Failed to export CSV');
    }
  };

  const showMessage = (type, text) => {
    setMessage({ type, text });
    setTimeout(() => setMessage({ type: '', text: '' }), 3000);
  };

  const handleDeleteAll = async () => {
    if (!window.confirm('Are you sure you want to delete ALL timetables? This action cannot be undone.')) {
      return;
    }

    setLoading(true);
    try {
      await timetableAPI.deleteAll();
      setTimetables([]);
      setSelectedId('');
      showMessage('success', 'All timetables deleted successfully');
    } catch (error) {
      showMessage('error', 'Failed to delete timetables');
    } finally {
      setLoading(false);
    }
  };

  const handleDeleteBySelection = async () => {
    if (!selectedId) {
      showMessage('error', 'Please select a class or teacher first');
      return;
    }

    const entityName = viewType === 'class' ? 'class' : 'teacher';
    if (!window.confirm(`Are you sure you want to delete all timetables for this ${entityName}?`)) {
      return;
    }

    setLoading(true);
    try {
      if (viewType === 'class') {
        await timetableAPI.deleteByClass(selectedId);
      } else {
        await timetableAPI.deleteByTeacher(selectedId);
      }
      setTimetables([]);
      showMessage('success', `Timetable for ${entityName} deleted successfully`);
    } catch (error) {
      showMessage('error', `Failed to delete timetable for ${entityName}`);
    } finally {
      setLoading(false);
    }
  };

  const getTimetableForDayAndTime = (day, time) => {
    return timetables.find(
      tt => tt.day === day && tt.startTime === time
    );
  };

  // Get unique time slots from timetables
  const getTimeSlots = () => {
    const slots = [...new Set(timetables.map(tt => tt.startTime))];
    return slots.sort();
  };

  return (
    <div>
      <div className="card">
        <h2 className="card-title">View Timetable</h2>

        {message.text && (
          <div className={`alert alert-${message.type}`}>
            {message.text}
          </div>
        )}

        <div className="grid grid-3" style={{ marginBottom: '20px' }}>
          <div className="form-group">
            <label className="form-label">View By</label>
            <select
              className="form-select"
              value={viewType}
              onChange={(e) => {
                setViewType(e.target.value);
                setSelectedId('');
                setTimetables([]);
              }}
            >
              <option value="class">Class</option>
              <option value="teacher">Teacher</option>
            </select>
          </div>

          <div className="form-group">
            <label className="form-label">
              Select {viewType === 'class' ? 'Class' : 'Teacher'}
            </label>
            <select
              className="form-select"
              value={selectedId}
              onChange={(e) => setSelectedId(e.target.value)}
            >
              <option value="">Choose...</option>
              {viewType === 'class'
                ? classes.map(c => (
                    <option key={c.classId} value={c.classId}>
                      {c.name}
                    </option>
                  ))
                : teachers.map(t => (
                    <option key={t.teacherId} value={t.teacherId}>
                      {t.name}
                    </option>
                  ))}
            </select>
          </div>

          <div className="form-group" style={{ display: 'flex', alignItems: 'flex-end', gap: '10px' }}>
            <button
              className="btn btn-primary"
              onClick={loadTimetable}
              disabled={loading || !selectedId}
            >
              {loading ? 'Loading...' : 'View Timetable'}
            </button>
          </div>
        </div>

        {/* Delete Actions */}
        <div style={{ marginBottom: '20px', display: 'flex', gap: '10px', flexWrap: 'wrap' }}>
          <button 
            className="btn btn-danger" 
            onClick={handleDeleteBySelection}
            disabled={loading || !selectedId}
          >
            🗑️ Delete {viewType === 'class' ? 'Class' : 'Teacher'} Timetable
          </button>
          <button 
            className="btn btn-danger" 
            onClick={handleDeleteAll}
            disabled={loading}
          >
            🗑️ Delete All Timetables
          </button>
        </div>

        {timetables.length > 0 && (
          <>
            <div style={{ marginBottom: '20px', display: 'flex', gap: '10px' }}>
              <button className="btn btn-success" onClick={handleExportPDF}>
                📄 Export PDF
              </button>
              <button className="btn btn-success" onClick={handleExportCSV}>
                📊 Export CSV
              </button>
            </div>

            <div style={{ overflowX: 'auto' }}>
              <table className="table">
                <thead>
                  <tr>
                    <th>Time</th>
                    {days.map(day => (
                      <th key={day}>{day}</th>
                    ))}
                  </tr>
                </thead>
                <tbody>
                  {getTimeSlots().map(timeSlot => (
                    <tr key={timeSlot}>
                      <td style={{ fontWeight: 'bold', whiteSpace: 'nowrap' }}>
                        {timeSlot}
                      </td>
                      {days.map(day => {
                        const entry = getTimetableForDayAndTime(day, timeSlot);
                        return (
                          <td key={day} style={{ minWidth: '150px' }}>
                            {entry ? (
                              <div style={{ padding: '5px', background: '#e3f2fd', borderRadius: '4px' }}>
                                <div style={{ fontWeight: 'bold', color: '#1976d2' }}>
                                  {entry.subjectName}
                                </div>
                                <div style={{ fontSize: '0.9em', color: '#555' }}>
                                  {viewType === 'class' ? entry.teacherName : entry.className}
                                </div>
                                <div style={{ fontSize: '0.8em', color: '#777' }}>
                                  {entry.roomName}
                                </div>
                              </div>
                            ) : (
                              <div style={{ color: '#999' }}>-</div>
                            )}
                          </td>
                        );
                      })}
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          </>
        )}
      </div>
    </div>
  );
}

export default TimetableView;
