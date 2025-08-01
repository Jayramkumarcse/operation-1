import axios from 'axios';

const API_URL = '/api/auth';

const authService = {
  login: async (credentials) => {
    const response = await axios.post(`${API_URL}/signin`, credentials);
    return response.data;
  },

  register: async (userData) => {
    const response = await axios.post(`${API_URL}/signup`, userData);
    return response.data;
  },

  checkEmailAvailability: async (email) => {
    const response = await axios.post(`${API_URL}/check-email?email=${email}`);
    return response.data;
  },
};

export default authService;