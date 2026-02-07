package com.example.shop62.repository;

import com.example.shop62.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepositoryPostres extends JpaRepository<User, Long> {
}

