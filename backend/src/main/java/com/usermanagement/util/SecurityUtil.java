package com.usermanagement.util;

import com.usermanagement.entity.User;
import com.usermanagement.mapper.UserMapper;
import com.usermanagement.mapper.UserRoleMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 安全工具类
 */
@Component
public class SecurityUtil {

    private static final Logger logger = LoggerFactory.getLogger(SecurityUtil.class);

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserRoleMapper userRoleMapper;

    private static final ThreadLocal<String> currentUsername = new ThreadLocal<>();

    /**
     * 设置当前用户名
     */
    public void setCurrentUsername(String username) {
        currentUsername.set(username);
    }

    /**
     * 获取当前用户名
     */
    public String getCurrentUsername() {
        return currentUsername.get();
    }

    /**
     * 清除当前用户信息
     */
    public void clear() {
        currentUsername.remove();
    }

    /**
     * 获取当前用户ID
     */
    public Long getCurrentUserId() {
        String username = getCurrentUsername();
        if (username == null) {
            return null;
        }
        User user = userMapper.selectOne(
                new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<User>()
                        .eq(User::getUsername, username)
        );
        return user != null ? user.getId() : null;
    }

    /**
     * 获取当前用户的角色列表
     */
    public List<String> getCurrentUserRoles() {
        Long userId = getCurrentUserId();
        if (userId == null) {
            return List.of();
        }
        return userRoleMapper.selectRoleCodesByUserId(userId);
    }

    /**
     * 检查当前用户是否有管理员权限
     */
    public boolean isAdmin() {
        List<String> roles = getCurrentUserRoles();
        return roles.contains("ROLE_ADMIN");
    }

    /**
     * 验证token并设置当前用户
     */
    public boolean validateTokenAndSetUser(String token) {
        try {
            if (token == null || token.isEmpty()) {
                return false;
            }
            if (!jwtUtil.validateToken(token)) {
                return false;
            }
            String username = jwtUtil.getUsernameFromToken(token);
            setCurrentUsername(username);
            return true;
        } catch (Exception e) {
            logger.error("Token验证失败", e);
            return false;
        }
    }
}
