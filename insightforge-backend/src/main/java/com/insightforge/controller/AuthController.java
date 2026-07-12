package com.insightforge.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.insightforge.common.Result;
import com.insightforge.dto.LoginRequest;
import com.insightforge.dto.LoginResponse;

import jakarta.validation.Valid;

//用来处理用户认证相关的请求
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @PostMapping("/login")//处理登录请求,POST请求，接收前端传来的用户名和密码，返回JWT令牌和用户信息
    public Result<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        if (!"admin".equals(request.getUsername()) || !"123456".equals(request.getPassword())) {
            return Result.fail(401, "用户名或密码错误");
        }

        String token = "mock-token-admin";

        LoginResponse response = new LoginResponse(
                token,
                "admin",
                "系统管理员"
        );

        return Result.success(response);
    }

    @GetMapping("/me")//处理获取当前用户信息的请求，GET请求，返回当前登录用户的信息
    public Result<LoginResponse> me() {
        LoginResponse response = new LoginResponse(
                "mock-token-admin",
                "admin",
                "系统管理员"
        );

        return Result.success(response);
    }
}
