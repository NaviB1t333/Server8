package com.example.server8.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {
    // 注册接口（放行）
    @PostMapping
    public String register(){
        return "Server8：注册接口放行成功";
    }
    // 登录接口（放行）
    @PostMapping("/login")
    public String login(){
        return "Server8：登录接口放行成功";
    }
    // 需认证接口（拦截）
    @PostMapping("/info")
    public String info(){
        return "Server8：用户信息（需登录）";
    }
}