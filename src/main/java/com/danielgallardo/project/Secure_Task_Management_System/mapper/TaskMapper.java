package com.danielgallardo.project.Secure_Task_Management_System.mapper;

import com.danielgallardo.project.Secure_Task_Management_System.model.dto.TaskResponse;
import com.danielgallardo.project.Secure_Task_Management_System.model.entity.Task;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    @Mapping(source = "status.name", target = "status")
    TaskResponse toTaskResponse(Task task);
}
