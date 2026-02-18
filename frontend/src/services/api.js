import axios from 'axios';

const API_BASE_URL = process.env.REACT_APP_API_URL || 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Student API
export const studentAPI = {
  getAllStudents: () => api.get('/students'),
  getStudentById: (id) => api.get(`/students/${id}`),
  createStudent: (data) => api.post('/students', data),
  updateStudent: (id, data) => api.put(`/students/${id}`, data),
  deleteStudent: (id) => api.delete(`/students/${id}`),
  addCourse: (studentId, courseId) => api.post(`/students/${studentId}/courses/${courseId}`),
  removeCourse: (studentId, courseId) => api.delete(`/students/${studentId}/courses/${courseId}`),
};

// Course API
export const courseAPI = {
  getAllCourses: () => api.get('/courses'),
  getCourseById: (id) => api.get(`/courses/${id}`),
  createCourse: (data) => api.post('/courses', data),
  updateCourse: (id, data) => api.put(`/courses/${id}`, data),
  deleteCourse: (id) => api.delete(`/courses/${id}`),
};

// Availability API
export const availabilityAPI = {
  getAllAvailability: () => api.get('/availability'),
  getAvailabilityByStudent: (studentId) => api.get(`/availability/student/${studentId}`),
  createAvailability: (studentId, data) => api.post('/availability', data, {
    params: { studentId },
  }),
  updateAvailability: (id, data) => api.put(`/availability/${id}`, data),
  deleteAvailability: (id) => api.delete(`/availability/${id}`),
};

// Matching API
export const matchingAPI = {
  findMatches: (studentId) => api.get(`/matches/student/${studentId}`),
};

export default api;
