import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Teachers API
export const teacherAPI = {
  getAll: () => api.get('/teachers'),
  getById: (id) => api.get(`/teachers/${id}`),
  create: (data) => api.post('/teachers', data),
  update: (id, data) => api.put(`/teachers/${id}`, data),
  delete: (id) => api.delete(`/teachers/${id}`),
};

// Subjects API
export const subjectAPI = {
  getAll: () => api.get('/subjects'),
  getById: (id) => api.get(`/subjects/${id}`),
  create: (data) => api.post('/subjects', data),
  update: (id, data) => api.put(`/subjects/${id}`, data),
  delete: (id) => api.delete(`/subjects/${id}`),
};

// Rooms API
export const roomAPI = {
  getAll: () => api.get('/rooms'),
  getById: (id) => api.get(`/rooms/${id}`),
  create: (data) => api.post('/rooms', data),
  update: (id, data) => api.put(`/rooms/${id}`, data),
  delete: (id) => api.delete(`/rooms/${id}`),
};

// Classes API
export const classAPI = {
  getAll: () => api.get('/classes'),
  getById: (id) => api.get(`/classes/${id}`),
  create: (data) => api.post('/classes', data),
  update: (id, data) => api.put(`/classes/${id}`, data),
  delete: (id) => api.delete(`/classes/${id}`),
};

// Timetable API
export const timetableAPI = {
  getAll: () => api.get('/timetable'),
  getByClass: (classId) => api.get(`/timetable/class/${classId}`),
  getByTeacher: (teacherId) => api.get(`/timetable/teacher/${teacherId}`),
  getByRoom: (roomId) => api.get(`/timetable/room/${roomId}`),
  create: (data) => api.post('/timetable', data),
  update: (id, data) => api.put(`/timetable/${id}`, data),
  delete: (id) => api.delete(`/timetable/${id}`),
  deleteByClass: (classId) => api.delete(`/timetable/class/${classId}`),
  deleteByTeacher: (teacherId) => api.delete(`/timetable/teacher/${teacherId}`),
  deleteAll: () => api.delete('/timetable'),
  generate: (data) => api.post('/timetable/generate', data),
};

// Export API
export const exportAPI = {
  exportClassPDF: (classId) => {
    return api.get(`/export/class/${classId}/pdf`, { responseType: 'blob' });
  },
  exportClassCSV: (classId) => {
    return api.get(`/export/class/${classId}/csv`, { responseType: 'blob' });
  },
  exportTeacherPDF: (teacherId) => {
    return api.get(`/export/teacher/${teacherId}/pdf`, { responseType: 'blob' });
  },
  exportTeacherCSV: (teacherId) => {
    return api.get(`/export/teacher/${teacherId}/csv`, { responseType: 'blob' });
  },
};

export default api;
