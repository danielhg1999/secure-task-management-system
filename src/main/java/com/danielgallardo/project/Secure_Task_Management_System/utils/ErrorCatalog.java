package com.danielgallardo.project.Secure_Task_Management_System.utils;

import lombok.Getter;

@Getter
public enum ErrorCatalog {
    ROL_NOT_FOUND("ERR_USER_001", "Rol not found."),
    USER_NOT_FOUND("ERR_USER_002", "User not found."),
    CHANGE_ROL("ERR_USER_003", "Change rol's user not allow."),
    STATUS_NOT_FOUND("ERR_TASK_001", "Status of task not found."),
    TASK_NOT_FOUND("ERR_TASK_002", "Task not found."),
    INVALID_PARAMETERS("ERR_PARAM_001", "Invalid parameters."),
    GENERIC_ERROR("ERR_GEN_001", "An unexpected error occurred.");

    private final String code;
    private final String message;

    ErrorCatalog(String message, String code) {
        this.message = message;
        this.code = code;
    }
}
