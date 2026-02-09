package com.example.shop62.repository;

import com.example.shop62.model.SMS;
import org.springframework.data.jpa.repository.JpaRepository;

// JPA-репозиторий, заменяет SMSRepositoryMap

public interface SMSRepositoryPostgres extends JpaRepository<SMS, Long> {
}
