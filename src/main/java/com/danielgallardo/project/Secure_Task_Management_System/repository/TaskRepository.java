package com.danielgallardo.project.Secure_Task_Management_System.repository;

import com.danielgallardo.project.Secure_Task_Management_System.model.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Integer> {
    List<Task> findByUser_Id(int id);
}
