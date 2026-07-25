package com.avn.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.avn.model.Admin;
import com.avn.repository.AdminRepository;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    public Admin addAdmin(Admin admin) {
        return adminRepository.save(admin);
    }

    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }

    public Admin getAdminById(Long id) {
        return adminRepository.findById(id).orElse(null);
    }

    public Admin updateAdmin(Long id, Admin admin) {

        Admin existingAdmin = adminRepository.findById(id).orElse(null);

        if (existingAdmin != null) {

            existingAdmin.setName(admin.getName());
            existingAdmin.setEmail(admin.getEmail());
            existingAdmin.setPassword(admin.getPassword());

            return adminRepository.save(existingAdmin);
        }

        return null;
    }

    public void deleteAdmin(Long id) {
        adminRepository.deleteById(id);
    }
    public Admin login(String email, String password) {

        Admin admin = adminRepository.findByEmail(email).orElse(null);

        if(admin != null && admin.getPassword().equals(password)) {
            return admin;
        }

        return null;
    }

    }
    
