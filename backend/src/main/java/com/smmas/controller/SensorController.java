package com.smmas.controller;

import java.time.Instant;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.smmas.model.Alert;
import com.smmas.model.SensorData;
import com.smmas.repository.AlertRepository;
import com.smmas.repository.SensorDataRepository;

record SensorDataRequest(String machine_id, Double temperature, Double pressure, Double humidity, Double vibration, String timestamp) {}

@RestController
@RequestMapping("/api/sensors")
@Validated
public class SensorController {
    private final SensorDataRepository repo;
    private final AlertRepository alerts;
    private final SimpMessagingTemplate ws;

    public SensorController(SensorDataRepository repo, AlertRepository alerts, SimpMessagingTemplate ws){
        this.repo = repo; this.alerts = alerts; this.ws = ws;
    }

    @PostMapping("/data")
    public SensorData ingest(@RequestBody SensorDataRequest req){
        SensorData s = new SensorData();
        s.setMachineId(req.machine_id());
        s.setTemperature(req.temperature());
        s.setPressure(req.pressure());
        s.setHumidity(req.humidity());
        s.setVibration(req.vibration());
        s.setTimestamp(req.timestamp()!=null? Instant.parse(req.timestamp()) : Instant.now());
        SensorData saved = repo.save(s);

        if (saved.getTemperature()!=null && saved.getTemperature() > 1000){
            Alert a = new Alert();
            a.setMachineId(saved.getMachineId());
            a.setMessage("Temperature high: "+saved.getTemperature());
            a.setSeverity("CRITICAL");
            a.setCreatedAt(Instant.now());
            alerts.save(a);
            ws.convertAndSend("/topic/alerts", a);
        }
        ws.convertAndSend("/topic/telemetry", saved);
        return saved;
    }
}
