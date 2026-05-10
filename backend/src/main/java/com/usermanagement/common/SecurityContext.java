package com.usermanagement.common;

import com.usermanagement.entity.Role;
import com.usermanagement.entity.User;

import java.util.List;

public class SecurityContext {

    private static final ThreadLocal<User> currentUser = new ThreadLocal<>();
    private static final ThreadLocal<List<Role>> currentRoles = new ThreadLocal<>();

    public static void setCurrentUser(User user) {
        currentUser.set(user);
    }

    public static User getCurrentUser() {
        return currentUser.get();
    }

    public static void setCurrentRoles(List<Role> roles) {
        currentRoles.set(roles);
    }

    public static List<Role> getCurrentRoles() {
        return currentRoles.get();
    }

    public static boolean hasRole(String roleCode) {
        List<Role> roles = currentRoles.get();
        if (roles == null) {
            return false;
        }
        return roles.stream().anyMatch(role -> role.getCode().equals(roleCode));
    }

    public static boolean isAdmin() {
        return hasRole("ROLE_ADMIN");
    }

    public static void clear() {
        currentUser.remove();
        currentRoles.remove();
    }
}
