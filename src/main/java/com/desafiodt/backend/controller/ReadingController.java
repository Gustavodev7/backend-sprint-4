package com.desafiodt.backend.controller;

import com.desafiodt.backend.model.Reading;
import com.desafiodt.backend.repository.ReadingRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/readings")
public class ReadingController {

    private final ReadingRepository readingRepository;

    public ReadingController(ReadingRepository readingRepository) {
        this.readingRepository = readingRepository;
    }

    // POST /api/readings
    @PostMapping
    public ResponseEntity<Reading> createReading(@RequestBody Reading reading) {
        // se timestamp não vier, seta agora
        if (reading.getTimestamp() == null) {
            reading.setTimestamp(LocalDateTime.now());
        }
        Reading saved = readingRepository.save(reading);
        return ResponseEntity.ok(saved);
    }

    // GET /api/readings
    @GetMapping
    public ResponseEntity<List<Reading>> getAllReadings() {
        return ResponseEntity.ok(readingRepository.findAll());
    }

    // GET /api/readings/{sensorId}
    @GetMapping("/{sensorId}")
    public ResponseEntity<List<Reading>> getReadingsBySensor(@PathVariable String sensorId) {
        return ResponseEntity.ok(readingRepository.findBySensorId(sensorId));
    }
}
