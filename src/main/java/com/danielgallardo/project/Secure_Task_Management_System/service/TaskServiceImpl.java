package com.danielgallardo.project.Secure_Task_Management_System.service;

import com.danielgallardo.project.Secure_Task_Management_System.exception.StatusNotFoundException;
import com.danielgallardo.project.Secure_Task_Management_System.exception.TaskNotFoundException;
import com.danielgallardo.project.Secure_Task_Management_System.mapper.TaskMapper;
import com.danielgallardo.project.Secure_Task_Management_System.model.dto.CreateTaskRequest;
import com.danielgallardo.project.Secure_Task_Management_System.model.dto.TaskResponse;
import com.danielgallardo.project.Secure_Task_Management_System.model.entity.Task;
import com.danielgallardo.project.Secure_Task_Management_System.repository.StatusRepository;
import com.danielgallardo.project.Secure_Task_Management_System.repository.TaskRepository;
import com.danielgallardo.project.Secure_Task_Management_System.security.AuthenticatedUserProvider;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import static com.danielgallardo.project.Secure_Task_Management_System.utils.Constants.STATUS_TASK_COMPLETED;

@AllArgsConstructor
@Service
public class TaskServiceImpl implements TaskService{

    private final TaskRepository taskRepository;
    private final StatusRepository statusRepository;
    private final AuthenticatedUserProvider authenticatedUserProvider;
    private final TaskMapper taskMapper;

    @Override
    public TaskResponse findById(int id) {
        return taskRepository.findById(id)
                .map(taskMapper::toTaskResponse)
                .orElseThrow(TaskNotFoundException::new);
    }

    @Override
    public List<TaskResponse> findByUserId() {
        return taskRepository.findByUser_Id(authenticatedUserProvider.getCurrentUser().getId())
                .stream()
                .map(taskMapper::toTaskResponse)
                .collect(Collectors.toList());
    }

    @Override
    public TaskResponse create(CreateTaskRequest request) {
        return statusRepository.findById(request.getIdStatus())
                .map(status -> {
                    Task task = new Task();
                    task.setTitle(request.getTitle());
                    task.setDescription(request.getDescription());
                    task.setCreatedAt(LocalDate.now());
                    task.setDueDate(request.getDueDate());
                    task.setStatus(status);
                    task.setUser(authenticatedUserProvider.getCurrentUser());
                    return taskRepository.save(task);
                })
                .map(taskMapper::toTaskResponse)
                .orElseThrow(StatusNotFoundException::new);
    }

    @Override
    public TaskResponse update(int id, CreateTaskRequest request) {
        return taskRepository.findById(id)
                .map(task -> statusRepository.findById(request.getIdStatus())
                        .map(status -> {
                            task.setTitle(request.getTitle());
                            task.setDescription(request.getDescription());
                            task.setDueDate(request.getDueDate());
                            task.setStatus(status);
                            if (status.getName().equals(STATUS_TASK_COMPLETED)) task.setEndDate(LocalDate.now());
                            return taskRepository.save(task);
                        }).orElseThrow(StatusNotFoundException::new)
                )
                .map(taskMapper::toTaskResponse)
                .orElseThrow(TaskNotFoundException::new);
    }

    @Override
    public void deleteById(int id) {
        if (taskRepository.findById(id).isEmpty()) throw new TaskNotFoundException();
        taskRepository.deleteById(id);
    }
}
