package com.example.sleepenvironmentbackend.controller;

import com.example.sleepenvironmentbackend.model.SensorReading;
import com.example.sleepenvironmentbackend.service.SensorReadingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/readings")
public class SensorReadingController {

    private final SensorReadingService service;

    public SensorReadingController(SensorReadingService service) {
        this.service = service;
    }

    // Get readings by ID
    @GetMapping("/{id}")
    public ResponseEntity<SensorReading> getById(@PathVariable String id) throws Exception {
        SensorReading r = service.getById(id);
        return r != null ? ResponseEntity.ok(r) : ResponseEntity.notFound().build();
    }

    // Get most recent reading by ID
    @GetMapping("/latest")
    public ResponseEntity<SensorReading> latest(@RequestParam String uuid) throws Exception {
        SensorReading r = service.getLatestForUser(uuid);
        return r != null ? ResponseEntity.ok(r) : ResponseEntity.notFound().build();
    }

    // GET /api/readings/user/h1ztXPRevUMpalRCN7tePsdYTur2
    // Get all readings for a specific user
    @GetMapping("/user/{uuid}")
    public List<SensorReading> getAllByUser(@PathVariable String uuid) throws Exception {
        return service.getAllForUser(uuid);
    }
}
