package com.danielgallardo.project.Secure_Task_Management_System.service;

import com.danielgallardo.project.Secure_Task_Management_System.exception.RolNotFoundException;
import com.danielgallardo.project.Secure_Task_Management_System.exception.UserNotChangeRolException;
import com.danielgallardo.project.Secure_Task_Management_System.exception.UserNotFoundException;
import com.danielgallardo.project.Secure_Task_Management_System.mapper.UserMapper;
import com.danielgallardo.project.Secure_Task_Management_System.model.dto.CreateUserRequest;
import com.danielgallardo.project.Secure_Task_Management_System.model.dto.UserResponse;
import com.danielgallardo.project.Secure_Task_Management_System.model.entity.User;
import com.danielgallardo.project.Secure_Task_Management_System.repository.RolRepository;
import com.danielgallardo.project.Secure_Task_Management_System.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import static com.danielgallardo.project.Secure_Task_Management_System.utils.Constants.ID_USER;

@AllArgsConstructor
@Service
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final RolRepository rolRepository;
    private final UserMapper userMapper;

    //Implementation of findByEmail method to get a user by email
    @Override
    public User findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(UserNotFoundException::new);
    }

    //Implementation of save method to save a user and assigned a role
    @Override
    public UserResponse save(CreateUserRequest request) {
        return rolRepository.findById(request.getIdRol())
                .map(rol -> {
                    User user = new User();
                    user.setFirstName(request.getFirstName());
                    user.setLastName(request.getLastName());
                    user.setEmail(request.getEmail());
                    user.setPassword(request.getPassword());
                    user.setRol(rol);
                    return userRepository.save(user);
                }).map(userMapper::toUserResponse)
                .orElseThrow(RolNotFoundException::new); //Add an owner exception
    }

    //Implementation to get all users and their respective tasks
    @Override
    public List<UserResponse> findAllWithTasks() {
        return userRepository.findByRol_Id(ID_USER)
                .stream()
                .map(userMapper::toUserResponse)
                .collect(Collectors.toList());
    }

    //Implementation to update/modify a user's data by id
    @Override
    public UserResponse update(int id, CreateUserRequest request) {
        return userRepository.findById(id)
                .map(user -> {
                    if (!user.getRol().getId().equals(request.getIdRol())) {
                        throw new UserNotChangeRolException();
                    }
                    user.setFirstName(request.getFirstName());
                    user.setLastName(request.getLastName());
                    user.setEmail(request.getEmail());
                    user.setPassword(request.getPassword());
                    return userRepository.save(user);
                })
                .map(userMapper::toUserResponse)
                .orElseThrow(UserNotFoundException::new);
    }

    //Implementation to delete a user by their id
    @Override
    public void deleteById(int id) {
        if (userRepository.findById(id).isEmpty()) throw new UserNotFoundException();
        userRepository.deleteById(id);
    }

}
