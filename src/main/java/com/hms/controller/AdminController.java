package com.hms.controller;

import org.springframework.web.bind.annotation.*;
import com.hms.model.Admin;
import com.hms.service.AdminService;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping("/register")
    public Admin registerAdmin(@RequestBody Admin admin) {
        return adminService.saveAdmin(admin);
    }

    @PostMapping("/login")
    public String login(@RequestBody Admin admin) {
        boolean valid = adminService.validateLogin(admin.getUsername(), admin.getPassword());
        return valid ? "Login Successful" : "Invalid Credentials";
    }
}
