package com.danielgallardo.project.Secure_Task_Management_System.model.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
public class UserResponse {

    private int id;
    private String name;
    private String email;
    private String rol;
    private List<TaskResponse> tasks;
}
