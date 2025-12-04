import { createApp } from 'vue'
import './style.css'
import App from './App.vue'
import router from './router'
import axios from 'axios'

// Use a relative `/api` base URL in development so the Vite proxy handles requests
// If you have a production API URL, set `VITE_API_URL` in your environment and it will be used.
axios.defaults.baseURL = import.meta.env.VITE_API_URL || '/api'

createApp(App)
  .use(router)
  .mount('#app')
