package com.usermanagement.controller;

import com.usermanagement.common.Result;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

/**
 * 测试控制器
 */
@RestController
@RequestMapping("/api/test")
@CrossOrigin(origins = "*")
public class TestController {

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    /**
     * 生成密码哈希（仅用于开发测试）
     */
    @GetMapping("/encode/{password}")
    public Result<String> encodePassword(@PathVariable String password) {
        String encoded = passwordEncoder.encode(password);
        return Result.success(encoded);
    }

    /**
     * 验证密码
     */
    @GetMapping("/verify")
    public Result<Boolean> verifyPassword(
            @RequestParam String password,
            @RequestParam String hash) {
        boolean matches = passwordEncoder.matches(password, hash);
        return Result.success(matches);
    }
}
