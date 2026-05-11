package com.usermanagement.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.usermanagement.common.Result;
import com.usermanagement.util.SecurityUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * JWT认证拦截器
 */
@Component
public class JwtInterceptor implements HandlerInterceptor {

    private static final Logger logger = LoggerFactory.getLogger(JwtInterceptor.class);

    @Autowired
    private SecurityUtil securityUtil;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 放行OPTIONS请求
        if ("OPTIONS".equals(request.getMethod())) {
            return true;
        }

        String path = request.getRequestURI();
        logger.debug("请求路径: {}", path);

        // 登录接口放行
        if (path.contains("/api/auth/login")) {
            return true;
        }

        // 获取token
        String token = request.getHeader("Authorization");
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);
        }

        // 验证token
        if (!securityUtil.validateTokenAndSetUser(token)) {
            logger.warn("Token验证失败，路径: {}", path);
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write(objectMapper.writeValueAsString(Result.error("未登录或Token已过期")));
            return false;
        }

        // 管理接口需要管理员权限
        if (isAdminApi(path)) {
            if (!securityUtil.isAdmin()) {
                logger.warn("用户无管理员权限，路径: {}", path);
                response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                response.setContentType("application/json;charset=UTF-8");
                response.getWriter().write(objectMapper.writeValueAsString(Result.error("无权限访问")));
                return false;
            }
        }

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        // 清除当前用户信息
        securityUtil.clear();
    }

    /**
     * 判断是否为管理接口（需要管理员权限）
     */
    private boolean isAdminApi(String path) {
        // 用户管理和菜单管理接口都需要管理员权限
        return path.contains("/api/users") || path.contains("/api/menus");
    }
}
