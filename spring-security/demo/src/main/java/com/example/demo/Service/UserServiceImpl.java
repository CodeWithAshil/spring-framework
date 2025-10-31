package com.example.demo.Service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Override
    @PreAuthorize("hasRole('USER')")
    public String getUserData() {
        return "User Data";
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public String getAdminData() {
        return "Admin Data";
    }

}
