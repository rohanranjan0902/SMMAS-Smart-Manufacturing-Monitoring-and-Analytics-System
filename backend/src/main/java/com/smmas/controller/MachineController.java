package com.smmas.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.smmas.repository.SensorDataRepository;

@RestController
@RequestMapping("/api/machine")
public class MachineController {
    private final SensorDataRepository dataRepo;
    public MachineController(SensorDataRepository dataRepo){ this.dataRepo = dataRepo; }

    @GetMapping("/{id}/latest")
    public ResponseEntity<?> latest(@PathVariable String id){
        return dataRepo.findTop1ByMachineIdOrderByTimestampDesc(id)
            .<ResponseEntity<?>>map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
}
