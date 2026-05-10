import request from '@/utils/request'

export const authApi = {
    // 登录
    login(data) {
        return request.post('/auth/login', data)
    },

    // 登出
    logout() {
        return request.post('/auth/logout')
    }
}

export const userApi = {
    // 获取用户列表
    getList(params) {
        return request.get('/users', { params })
    },

    // 获取用户详情
    getById(id) {
        return request.get(`/users/${id}`)
    },

    // 创建用户
    create(data) {
        return request.post('/users', data)
    },

    // 更新用户
    update(id, data) {
        return request.put(`/users/${id}`, data)
    },

    // 删除用户
    delete(id) {
        return request.delete(`/users/${id}`)
    }
}

export const menuApi = {
    // 获取菜单树
    getTree() {
        return request.get('/menus/tree')
    },

    // 获取菜单列表
    getList(params) {
        return request.get('/menus', { params })
    },

    // 获取菜单详情
    getById(id) {
        return request.get(`/menus/${id}`)
    },

    // 创建菜单
    create(data) {
        return request.post('/menus', data)
    },

    // 更新菜单
    update(id, data) {
        return request.put(`/menus/${id}`, data)
    },

    // 删除菜单
    delete(id) {
        return request.delete(`/menus/${id}`)
    }
}
