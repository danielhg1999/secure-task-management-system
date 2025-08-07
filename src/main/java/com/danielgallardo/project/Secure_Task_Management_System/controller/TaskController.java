package com.danielgallardo.project.Secure_Task_Management_System.controller;

import com.danielgallardo.project.Secure_Task_Management_System.model.dto.CreateTaskRequest;
import com.danielgallardo.project.Secure_Task_Management_System.model.dto.TaskResponse;
import com.danielgallardo.project.Secure_Task_Management_System.service.TaskService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@AllArgsConstructor
@RestController
@RequestMapping("/task")
public class TaskController {

    private final TaskService taskService;

    @GetMapping("/{id}")
    public TaskResponse findById(@PathVariable int id) {
        return taskService.findById(id);
    }

    @GetMapping("/get-all")
    public List<TaskResponse> findByUserId() {
        return taskService.findByUserId();
    }

    @PostMapping("/create")
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody CreateTaskRequest request) {
        TaskResponse response = taskService.create(request);
        return ResponseEntity
                .created(URI.create("/task/" + response.getId()))
                .body(response);
    }

    @PutMapping("/update/{id}")
    public TaskResponse update(@PathVariable int id, @Valid @RequestBody CreateTaskRequest request) {
        return taskService.update(id, request);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable int id) {
        taskService.deleteById(id);
    }

}
