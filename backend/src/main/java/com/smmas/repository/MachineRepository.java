package com.smmas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.smmas.model.Machine;

public interface MachineRepository extends JpaRepository<Machine, String> {}
