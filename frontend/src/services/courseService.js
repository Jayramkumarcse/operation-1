import axios from 'axios';

const API_URL = '/api/courses';

// Add authorization header to requests
const getAuthHeader = () => {
  const token = localStorage.getItem('token');
  return token ? { Authorization: `Bearer ${token}` } : {};
};

const courseService = {
  // Public endpoints
  getPublishedCourses: async (params = {}) => {
    const response = await axios.get(`${API_URL}/public`, { params });
    return response.data;
  },

  searchCourses: async (query, params = {}) => {
    const response = await axios.get(`${API_URL}/public/search`, {
      params: { query, ...params }
    });
    return response.data;
  },

  getCategories: async () => {
    const response = await axios.get(`${API_URL}/public/categories`);
    return response.data;
  },

  getCoursesByCategory: async (category, params = {}) => {
    const response = await axios.get(`${API_URL}/public/category/${category}`, { params });
    return response.data;
  },

  getFreeCourses: async (params = {}) => {
    const response = await axios.get(`${API_URL}/public/free`, { params });
    return response.data;
  },

  getPopularCourses: async (params = {}) => {
    const response = await axios.get(`${API_URL}/public/popular`, { params });
    return response.data;
  },

  getCourseById: async (id) => {
    const response = await axios.get(`${API_URL}/public/${id}`);
    return response.data;
  },

  // Authenticated endpoints
  getCourseDetails: async (id) => {
    const response = await axios.get(`${API_URL}/${id}`, {
      headers: getAuthHeader()
    });
    return response.data;
  },

  createCourse: async (courseData) => {
    const response = await axios.post(API_URL, courseData, {
      headers: getAuthHeader()
    });
    return response.data;
  },

  updateCourse: async (id, courseData) => {
    const response = await axios.put(`${API_URL}/${id}`, courseData, {
      headers: getAuthHeader()
    });
    return response.data;
  },

  updateCourseStatus: async (id, status) => {
    const response = await axios.patch(`${API_URL}/${id}/status`, null, {
      params: { status },
      headers: getAuthHeader()
    });
    return response.data;
  },

  deleteCourse: async (id) => {
    const response = await axios.delete(`${API_URL}/${id}`, {
      headers: getAuthHeader()
    });
    return response.data;
  },

  getInstructorCourses: async (params = {}) => {
    const response = await axios.get(`${API_URL}/my-courses`, {
      params,
      headers: getAuthHeader()
    });
    return response.data;
  },
};

export default courseService;