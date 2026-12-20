package com.jobportal.jobportal.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobportal.jobportal.entity.User;


public interface  UserRepository   extends JpaRepository<User, Long>{

    Optional<User> findByEmail(String email);

    List<User> findByRole(String role);

    long count();

    long countByRole(String role);

    
}
