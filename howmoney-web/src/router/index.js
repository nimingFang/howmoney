import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    component: () => import('@/layout/AppLayout.vue'),
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/views/Dashboard.vue'),
        meta: { title: '费用看板' }
      },
      {
        path: 'subscriptions',
        name: 'SubscriptionList',
        component: () => import('@/views/SubscriptionList.vue'),
        meta: { title: '订阅管理' }
      },
      {
        path: 'subscription/form',
        name: 'SubscriptionForm',
        component: () => import('@/views/SubscriptionForm.vue'),
        meta: { title: '添加订阅' }
      },
      {
        path: 'subscription/form/:id',
        name: 'SubscriptionEdit',
        component: () => import('@/views/SubscriptionForm.vue'),
        meta: { title: '编辑订阅' }
      },
      {
        path: 'calendar',
        name: 'BillCalendar',
        component: () => import('@/views/BillCalendar.vue'),
        meta: { title: '扣费日历' }
      },
      {
        path: 'settings',
        name: 'Settings',
        component: () => import('@/views/Settings.vue'),
        meta: { title: '分类设置' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
