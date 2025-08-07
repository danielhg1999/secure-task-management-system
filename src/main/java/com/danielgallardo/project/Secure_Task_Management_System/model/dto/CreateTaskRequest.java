package com.danielgallardo.project.Secure_Task_Management_System.model.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Getter
@NoArgsConstructor
public class CreateTaskRequest {

    @NotEmpty(message = "The title field can't be empty or null.")
    private String title;

    @NotEmpty(message = "The description field can't be empty or null.")
    private String description;

    @NotNull(message = "The dueDate field can't be null.")
    private LocalDate dueDate;

    @NotNull(message = "The idStatus field can't be null.")
    private Integer idStatus;

}
