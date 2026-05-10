package com.usermanagement.aspect;

import com.usermanagement.annotation.RequireLogin;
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
public class LoginAuthAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoginAuthAspect.class);

    @Pointcut("@annotation(com.usermanagement.annotation.RequireLogin)")
    public void loginRequiredMethod() {
    }

    @Around("loginRequiredMethod() && @annotation(requireLogin)")
    public Object checkLogin(ProceedingJoinPoint joinPoint, RequireLogin requireLogin) throws Throwable {
        if (SecurityContext.getCurrentUser() == null) {
            logger.warn("未登录用户尝试访问受限接口: {}", joinPoint.getSignature().getName());
            Map<String, Object> body = new HashMap<>();
            body.put("code", 401);
            body.put("message", "请先登录");
            body.put("data", null);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(body);
        }
        return joinPoint.proceed();
    }
}
