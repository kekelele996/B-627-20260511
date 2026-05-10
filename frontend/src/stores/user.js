import { defineStore } from 'pinia'
import { ref, computed } from 'vue'

export const useUserStore = defineStore('user', () => {
    const token = ref(localStorage.getItem('token') || '')
    const userInfo = ref(JSON.parse(localStorage.getItem('userInfo') || 'null'))
    const roles = ref(JSON.parse(localStorage.getItem('roles') || '[]'))

    const isAdmin = computed(() => {
        return roles.value.some(role => role.code === 'ROLE_ADMIN')
    })

    function setToken(newToken) {
        token.value = newToken
        localStorage.setItem('token', newToken)
    }

    function setUserInfo(info) {
        userInfo.value = info
        localStorage.setItem('userInfo', JSON.stringify(info))
    }

    function setRoles(newRoles) {
        roles.value = newRoles
        localStorage.setItem('roles', JSON.stringify(newRoles))
    }

    function hasRole(roleCode) {
        return roles.value.some(role => role.code === roleCode)
    }

    function logout() {
        token.value = ''
        userInfo.value = null
        roles.value = []
        localStorage.removeItem('token')
        localStorage.removeItem('userInfo')
        localStorage.removeItem('roles')
    }

    return {
        token,
        userInfo,
        roles,
        isAdmin,
        setToken,
        setUserInfo,
        setRoles,
        hasRole,
        logout
    }
})
