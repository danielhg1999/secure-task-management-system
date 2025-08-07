package com.danielgallardo.project.Secure_Task_Management_System.controller;

import com.danielgallardo.project.Secure_Task_Management_System.exception.RolNotFoundException;
import com.danielgallardo.project.Secure_Task_Management_System.exception.StatusNotFoundException;
import com.danielgallardo.project.Secure_Task_Management_System.exception.TaskNotFoundException;
import com.danielgallardo.project.Secure_Task_Management_System.exception.UserNotFoundException;
import com.danielgallardo.project.Secure_Task_Management_System.model.dto.ErrorResponse;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.stream.Collectors;

import static com.danielgallardo.project.Secure_Task_Management_System.utils.ErrorCatalog.*;

@RestControllerAdvice
public class GlobalControllerAdvice {

    @ResponseStatus(HttpStatus.NOT_MODIFIED)
    public ErrorResponse handleUserNotChangeRolException() {
        return ErrorResponse.builder()
                .code(CHANGE_ROL.getCode())
                .status(HttpStatus.NOT_MODIFIED)
                .message(CHANGE_ROL.getMessage())
                .timeStamp(LocalDateTime.now())
                .build();
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(RolNotFoundException.class)
    public ErrorResponse handleRolNotFoundException() {
        return ErrorResponse.builder()
                .code(ROL_NOT_FOUND.getCode())
                .status(HttpStatus.NOT_FOUND)
                .message(ROL_NOT_FOUND.getMessage())
                .timeStamp(LocalDateTime.now())
                .build();
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(UserNotFoundException.class)
    public ErrorResponse handleUserNotFoundException() {
        return ErrorResponse.builder()
                .code(USER_NOT_FOUND.getCode())
                .status(HttpStatus.NOT_FOUND)
                .message(USER_NOT_FOUND.getMessage())
                .timeStamp(LocalDateTime.now())
                .build();
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(StatusNotFoundException.class)
    public ErrorResponse handleStatusNotFoundException() {
        return ErrorResponse.builder()
                .code(STATUS_NOT_FOUND.getCode())
                .status(HttpStatus.NOT_FOUND)
                .message(STATUS_NOT_FOUND.getMessage())
                .timeStamp(LocalDateTime.now())
                .build();
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(TaskNotFoundException.class)
    public ErrorResponse handleTaskNotFoundException() {
        return ErrorResponse.builder()
                .code(TASK_NOT_FOUND.getCode())
                .status(HttpStatus.NOT_FOUND)
                .message(TASK_NOT_FOUND.getMessage())
                .timeStamp(LocalDateTime.now())
                .build();
    }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ErrorResponse handleMethodArgumentNotFoundException(MethodArgumentNotValidException exception) {
        BindingResult result = exception.getBindingResult();
        return ErrorResponse.builder()
                .code(INVALID_PARAMETERS.getCode())
                .status(HttpStatus.BAD_REQUEST)
                .message(INVALID_PARAMETERS.getMessage())
                .detailMessages(result.getFieldErrors()
                        .stream()
                        .map(DefaultMessageSourceResolvable::getDefaultMessage)
                        .collect(Collectors.toList()))
                .timeStamp(LocalDateTime.now())
                .build();
    }

    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(Exception.class)
    public ErrorResponse handleInternalServerError(Exception exception) {
        return ErrorResponse.builder()
                .code(GENERIC_ERROR.getCode())
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .message(GENERIC_ERROR.getMessage())
                .detailMessages(Collections.singletonList(exception.getMessage()))
                .build();
    }
}
