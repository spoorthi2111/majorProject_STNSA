package com.netwatch.backend.repository;

import com.netwatch.backend.model.Alert;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AlertRepository extends JpaRepository<Alert, Long> {
    List<Alert> findTop5ByOrderByTimestampDesc();
    Long countBySeverity(Alert.Severity severity); 
    // ADD THIS METHOD
}