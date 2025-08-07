package com.danielgallardo.project.Secure_Task_Management_System.mapper;

import com.danielgallardo.project.Secure_Task_Management_System.model.dto.UserResponse;
import com.danielgallardo.project.Secure_Task_Management_System.model.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = TaskMapper.class)
public interface UserMapper {

    @Mapping(expression = "java(user.getFirstName() + \" \" + user.getLastName())", target = "name")
    @Mapping(expression = "java(user.getRol().getName().equals(\"ROLE_ADMIN\") ? \"Admin\" : \"User\")",
            target = "rol")
    UserResponse toUserResponse(User user);
}
