package com.carbon.app.repository;

import com.carbon.app.model.EmissionLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmissionRepository extends JpaRepository<EmissionLog, Long> {
    List<EmissionLog> findByUserIdOrderByCreatedAt(Long userId);
}