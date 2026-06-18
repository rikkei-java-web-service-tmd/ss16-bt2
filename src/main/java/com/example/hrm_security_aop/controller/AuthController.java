package com.example.hrm_security_aop.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    // API public: khong can dang nhap van goi duoc.
    @GetMapping("/login")
    public String login() {
        return "API Public hoạt động!";
    }
}
