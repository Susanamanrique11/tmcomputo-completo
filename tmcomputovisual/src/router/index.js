import { createRouter, createWebHashHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'

const routes = [
  { path: '/', name: 'home', component: HomeView },
  { path: '/about', name: 'about', component: () => import('../views/AboutView.vue') },
  { path: '/usuarios', name: 'usuarios', component: () => import('../views/UsuariosView.vue') },
  { path: '/servicios', name: 'servicios', component: () => import('../views/ServiciosView.vue') },
  { path: '/ots', name: 'ots', component: () => import('../views/OtsView.vue') },
  { path: '/facturas', name: 'facturas', component: () => import('../views/FacturasView.vue') },
  { path: '/inventario', name: 'inventario', component: () => import('../views/InventarioView.vue') },

]

const router = createRouter({
  history: createWebHashHistory(),
  routes
})

export default router
