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

    // GET /api/readings/user/{uuid}
    // All readings for a user, newest first
    @GetMapping("/user/{uuid}")
    public List<SensorReading> getAllByUser(@PathVariable String uuid) throws Exception {
        return service.getAllForUser(uuid);
    }

    // GET /api/readings/user/{uuid}/latest
    // Most recent reading for a user
    @GetMapping("/user/{uuid}/latest")
    public ResponseEntity<SensorReading> latest(@PathVariable String uuid) throws Exception {
        SensorReading r = service.getLatestForUser(uuid);
        return r != null ? ResponseEntity.ok(r) : ResponseEntity.notFound().build();
    }

    // GET /api/readings/user/{uuid}/{id}
    // One reading by its document ID
    @GetMapping("/user/{uuid}/{id}")
    public ResponseEntity<SensorReading> getById(@PathVariable String uuid,
                                                 @PathVariable String id) throws Exception {
        SensorReading r = service.getById(uuid, id);
        return r != null ? ResponseEntity.ok(r) : ResponseEntity.notFound().build();
    }
}