package com.danielgallardo.project.Secure_Task_Management_System.controller;

import com.danielgallardo.project.Secure_Task_Management_System.model.dto.CreateUserRequest;
import com.danielgallardo.project.Secure_Task_Management_System.model.dto.UserResponse;
import com.danielgallardo.project.Secure_Task_Management_System.service.TaskService;
import com.danielgallardo.project.Secure_Task_Management_System.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@AllArgsConstructor
public class AdminController {

    private final UserService userService;
    private final TaskService taskService;

    @PostMapping("/create")
    public UserResponse create(@Valid @RequestBody CreateUserRequest request) {
        return userService.save(request);
    }

    @GetMapping("/get-all")
    public List<UserResponse> getAllWithTasks() {
        return userService.findAllWithTasks();
    }

    @DeleteMapping("/delete-task/{id}")
    public void deleteTaskById(@PathVariable int id) {
        taskService.deleteById(id);
    }

    @DeleteMapping("delete-user/{id}")
    public void deleteUserById(@PathVariable int id) {
        userService.deleteById(id);
    }

    @PutMapping("update/{id}")
    public UserResponse update(@PathVariable int id, @Valid @RequestBody CreateUserRequest request) {
        return userService.update(id, request);
    }
}
