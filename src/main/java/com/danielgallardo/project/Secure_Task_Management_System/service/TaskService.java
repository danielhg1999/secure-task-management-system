package com.danielgallardo.project.Secure_Task_Management_System.service;

import com.danielgallardo.project.Secure_Task_Management_System.model.dto.CreateTaskRequest;
import com.danielgallardo.project.Secure_Task_Management_System.model.dto.TaskResponse;

import java.util.List;

public interface TaskService {

    TaskResponse findById(int id);
    List<TaskResponse> findByUserId();
    TaskResponse create(CreateTaskRequest request);
    TaskResponse update(int id, CreateTaskRequest request);
    void deleteById(int id);
}
