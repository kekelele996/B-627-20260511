import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/stores/user'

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
                    meta: { title: '仪表盘', icon: 'DataAnalysis', roles: ['ROLE_ADMIN', 'ROLE_USER'] }
                },
                {
                    path: 'users',
                    name: 'Users',
                    component: () => import('@/views/Users.vue'),
                    meta: { title: '用户管理', icon: 'User', roles: ['ROLE_ADMIN'] }
                },
                {
                    path: 'menus',
                    name: 'Menus',
                    component: () => import('@/views/Menus.vue'),
                    meta: { title: '菜单管理', icon: 'Menu', roles: ['ROLE_ADMIN'] }
                }
            ]
        }
    ]
})

router.beforeEach((to, from, next) => {
    const userStore = useUserStore()

    if (to.meta.requiresAuth && !userStore.token) {
        next('/login')
    } else if (to.path === '/login' && userStore.token) {
        next('/')
    } else if (to.meta.roles && to.meta.roles.length > 0) {
        const hasRole = to.meta.roles.some(role => userStore.roles.includes(role))
        if (!hasRole) {
            next('/dashboard')
        } else {
            next()
        }
    } else {
        next()
    }
})

export default router
