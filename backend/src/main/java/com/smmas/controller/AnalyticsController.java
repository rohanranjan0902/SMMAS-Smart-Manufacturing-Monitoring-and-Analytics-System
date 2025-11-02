package com.smmas.controller;

import java.time.Instant;
import java.util.Map;
import org.springframework.web.bind.annotation.*;
import com.smmas.repository.SensorDataRepository;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {
    private final SensorDataRepository dataRepo;
    public AnalyticsController(SensorDataRepository dataRepo){ this.dataRepo = dataRepo; }

    @GetMapping("/report")
    public Map<String,Object> report(@RequestParam String machineId){
        Double avgT = dataRepo.avgTemperature(machineId);
        return Map.of(
            "machineId", machineId,
            "avgTemperature", avgT,
            "generatedAt", Instant.now().toString()
        );
    }
}
