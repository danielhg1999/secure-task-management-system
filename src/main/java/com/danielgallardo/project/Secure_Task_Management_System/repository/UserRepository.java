package com.danielgallardo.project.Secure_Task_Management_System.repository;

import com.danielgallardo.project.Secure_Task_Management_System.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByEmail(String email);
    List<User> findByRol_Id(int id);
}
