package com.danielgallardo.project.Secure_Task_Management_System.security;

import com.danielgallardo.project.Secure_Task_Management_System.model.entity.User;
import com.danielgallardo.project.Secure_Task_Management_System.security.userdetails.CustomUserDetails;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class AuthenticatedUserProvider {

    //Method to get the current user authenticated and their data
    public User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
        return customUserDetails.getUser();
    }
}
