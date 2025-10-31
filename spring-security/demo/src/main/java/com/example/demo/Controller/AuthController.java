package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.UserService;

import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }


    @GetMapping("/home")
    public String getMethodName() {
        return "welcome";
    }

    @GetMapping("/user")
    public String userAccess() {
        return userService.getUserData();
    }

    @GetMapping("/admin")
    public String adminAccess() {
        return userService.getAdminData();
    }
    
    @GetMapping("/access-denied")
    public String accessDenied() {
        return "Access Denied: You do not have permission to access this page.";
    }
    }
