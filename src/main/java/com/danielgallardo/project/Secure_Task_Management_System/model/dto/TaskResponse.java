package com.danielgallardo.project.Secure_Task_Management_System.model.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class TaskResponse {

    private int id;
    private String title;
    private String description;
    private LocalDate createdAt;
    private LocalDate dueDate;
    private LocalDate endDate;
    private String status;
}
