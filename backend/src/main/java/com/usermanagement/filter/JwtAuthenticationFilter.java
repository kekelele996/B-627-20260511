package com.usermanagement.filter;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.usermanagement.common.SecurityContext;
import com.usermanagement.entity.Role;
import com.usermanagement.entity.User;
import com.usermanagement.mapper.UserRoleMapper;
import com.usermanagement.service.UserService;
import com.usermanagement.util.JwtUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private static final Logger logger = LoggerFactory.getLogger(JwtAuthenticationFilter.class);

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserService userService;

    @Autowired
    private UserRoleMapper userRoleMapper;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        try {
            String authHeader = request.getHeader("Authorization");

            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                String token = authHeader.substring(7);

                if (jwtUtil.validateToken(token)) {
                    String username = jwtUtil.getUsernameFromToken(token);

                    LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
                    wrapper.eq(User::getUsername, username);
                    User user = userService.getOne(wrapper);

                    if (user != null && user.getStatus() == 1) {
                        List<Role> roles = userRoleMapper.selectRolesByUserId(user.getId());
                        SecurityContext.setCurrentUser(user);
                        SecurityContext.setCurrentRoles(roles);
                        logger.debug("用户 {} 认证成功，角色: {}", username, roles);
                    }
                }
            }

            filterChain.doFilter(request, response);
        } finally {
            SecurityContext.clear();
        }
    }
}
