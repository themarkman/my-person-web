import { createRouter, createWebHistory } from 'vue-router'
import Home from '../views/Home.vue'
import DocumentEdit from '../views/DocumentEdit.vue'
import DocumentDetail from '../views/DocumentDetail.vue'
import StockList from '../views/StockList.vue'
import StockDetail from '../views/StockDetail.vue'

const routes = [
  {
    path: '/',
    name: 'Home',
    component: Home
  },
  {
    path: '/edit/:id?',
    name: 'DocumentEdit',
    component: DocumentEdit
  },
  {
    path: '/document/:id',
    name: 'DocumentDetail',
    component: DocumentDetail
  },
  {
    path: '/stocks',
    name: 'StockList',
    component: StockList
  },
  {
    path: '/stock/:id',
    name: 'StockDetail',
    component: StockDetail
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
