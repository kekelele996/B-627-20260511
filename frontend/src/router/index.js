import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { ElMessage } from 'element-plus'

const router = createRouter({
    history: createWebHistory(),
    routes: [
        {
            path: '/login',
            name: 'Login',
            component: () => import('@/views/Login.vue'),
            meta: { requiresAuth: false }
        },
        {
            path: '/',
            component: () => import('@/layout/MainLayout.vue'),
            redirect: '/dashboard',
            meta: { requiresAuth: true },
            children: [
                {
                    path: 'dashboard',
                    name: 'Dashboard',
                    component: () => import('@/views/Dashboard.vue'),
                    meta: { title: '仪表盘', icon: 'DataAnalysis' }
                },
                {
                    path: 'users',
                    name: 'Users',
                    component: () => import('@/views/Users.vue'),
                    meta: { title: '用户管理', icon: 'User', requiresAdmin: true }
                },
                {
                    path: 'menus',
                    name: 'Menus',
                    component: () => import('@/views/Menus.vue'),
                    meta: { title: '菜单管理', icon: 'Menu', requiresAdmin: true }
                }
            ]
        }
    ]
})

// 路由守卫
router.beforeEach((to, from, next) => {
    const userStore = useUserStore()

    if (to.meta.requiresAuth && !userStore.token) {
        next('/login')
    } else if (to.path === '/login' && userStore.token) {
        next('/')
    } else if (to.meta.requiresAdmin && !userStore.isAdmin) {
        ElMessage.error('无权限访问该页面')
        next('/dashboard')
    } else {
        next()
    }
})

export default router
