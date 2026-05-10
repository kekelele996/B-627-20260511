package com.usermanagement.aspect;

import com.usermanagement.annotation.RequireAdmin;
import com.usermanagement.common.SecurityContext;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Aspect
@Component
public class AdminAuthAspect {

    private static final Logger logger = LoggerFactory.getLogger(AdminAuthAspect.class);

    @Pointcut("@annotation(com.usermanagement.annotation.RequireAdmin)")
    public void adminMethod() {
    }

    @Around("adminMethod() && @annotation(requireAdmin)")
    public Object checkAdmin(ProceedingJoinPoint joinPoint, RequireAdmin requireAdmin) throws Throwable {
        if (SecurityContext.getCurrentUser() == null) {
            logger.warn("未登录用户尝试访问受限接口: {}", joinPoint.getSignature().getName());
            Map<String, Object> body = new HashMap<>();
            body.put("code", 401);
            body.put("message", "请先登录");
            body.put("data", null);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(body);
        }
        if (!SecurityContext.isAdmin()) {
            logger.warn("非管理员用户尝试访问受限接口: {}", joinPoint.getSignature().getName());
            Map<String, Object> body = new HashMap<>();
            body.put("code", 403);
            body.put("message", "需要管理员权限");
            body.put("data", null);
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(body);
        }
        return joinPoint.proceed();
    }
}
