// shared/apiClient.js
import axios from 'axios';

const client = axios.create();

client.interceptors.request.use(config => {
  const token = window.APP_CONFIG?.token; // Thymeleafから渡された値
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

export default client;