package com.smmas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.smmas.model.Alert;

public interface AlertRepository extends JpaRepository<Alert, Long> {}
