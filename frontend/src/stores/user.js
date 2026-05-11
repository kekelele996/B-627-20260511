import { defineStore } from 'pinia'
import { ref, computed } from 'vue'

export const useUserStore = defineStore('user', () => {
    const token = ref(localStorage.getItem('token') || '')
    const userInfo = ref(JSON.parse(localStorage.getItem('userInfo') || 'null'))

    const isAdmin = computed(() => {
        if (!userInfo.value || !userInfo.value.roles) {
            return false
        }
        return userInfo.value.roles.includes('ROLE_ADMIN')
    })

    function setToken(newToken) {
        token.value = newToken
        localStorage.setItem('token', newToken)
    }

    function setUserInfo(info) {
        userInfo.value = info
        localStorage.setItem('userInfo', JSON.stringify(info))
    }

    function logout() {
        token.value = ''
        userInfo.value = null
        localStorage.removeItem('token')
        localStorage.removeItem('userInfo')
    }

    function hasRole(role) {
        if (!userInfo.value || !userInfo.value.roles) {
            return false
        }
        return userInfo.value.roles.includes(role)
    }

    return {
        token,
        userInfo,
        isAdmin,
        setToken,
        setUserInfo,
        logout,
        hasRole
    }
})
