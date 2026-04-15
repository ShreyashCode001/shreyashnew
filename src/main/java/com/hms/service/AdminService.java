package com.hms.service;

import org.springframework.stereotype.Service;
import com.hms.model.Admin;
import com.hms.repository.AdminRepository;
import java.util.Optional;

@Service
public class AdminService {

    private final AdminRepository adminRepository;

    public AdminService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    public Admin saveAdmin(Admin admin) {
        return adminRepository.save(admin);
    }

    public boolean validateLogin(String username, String password) {
        Optional<Admin> admin = adminRepository.findAll()
                .stream()
                .filter(a -> a.getUsername().equals(username) && a.getPassword().equals(password))
                .findFirst();
        return admin.isPresent();
    }
}
