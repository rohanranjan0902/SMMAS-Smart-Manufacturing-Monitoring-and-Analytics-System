package com.smmas.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.smmas.model.SensorData;

public interface SensorDataRepository extends JpaRepository<SensorData, Long> {
    Optional<SensorData> findTop1ByMachineIdOrderByTimestampDesc(String machineId);

    @Query("select avg(s.temperature) from SensorData s where s.machineId = ?1")
    Double avgTemperature(String machineId);
}
