package com.usermanagement.dto;

import com.usermanagement.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

/**
 * 登录响应DTO
 */
@Data
@AllArgsConstructor
public class LoginResponse {

    private String token;
    private UserInfo userInfo;
    private List<Role> roles;

    @Data
    @AllArgsConstructor
    public static class UserInfo {
        private Long id;
        private String username;
        private String nickname;
        private String email;
        private String phone;
        private String avatar;
    }
}
