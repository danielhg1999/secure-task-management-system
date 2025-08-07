package com.danielgallardo.project.Secure_Task_Management_System.repository;

import com.danielgallardo.project.Secure_Task_Management_System.model.entity.Status;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StatusRepository extends JpaRepository<Status, Integer> {
}
