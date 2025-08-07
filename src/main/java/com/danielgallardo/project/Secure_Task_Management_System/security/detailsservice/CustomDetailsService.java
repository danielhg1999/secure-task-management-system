package com.danielgallardo.project.Secure_Task_Management_System.security.detailsservice;

import com.danielgallardo.project.Secure_Task_Management_System.security.userdetails.CustomUserDetails;
import com.danielgallardo.project.Secure_Task_Management_System.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CustomDetailsService implements UserDetailsService {

    private final UserService userService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return new CustomUserDetails(userService.findByEmail(username));
    }
}
