package com.danielgallardo.project.Secure_Task_Management_System.model.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class CreateUserRequest {

    @NotEmpty(message = "The firstName field can't be empty or null.")
    private String firstName;

    @NotEmpty(message = "The lastName field can't be empty or null.")
    private String lastName;

    @NotEmpty(message = "The email field can't be empty or null.")
    private String email;

    @NotEmpty(message = "The password field can't be empty or null.")
    private String password;

    @NotNull(message = "The idRol field can't be null.")
    private Integer idRol;
}