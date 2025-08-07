package com.danielgallardo.project.Secure_Task_Management_System.service;

import com.danielgallardo.project.Secure_Task_Management_System.model.dto.CreateUserRequest;
import com.danielgallardo.project.Secure_Task_Management_System.model.dto.UserResponse;
import com.danielgallardo.project.Secure_Task_Management_System.model.entity.User;

import java.util.List;

//Interface with all the methods that a user have to execute
public interface UserService {

    User findByEmail(String email);
    UserResponse save(CreateUserRequest request);
    List<UserResponse> findAllWithTasks();
    UserResponse update(int id, CreateUserRequest request);
    void deleteById(int id);
}
