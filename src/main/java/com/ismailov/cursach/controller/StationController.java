package com.ismailov.cursach.controller;

import com.ismailov.cursach.dto.request.StationRequest;
import com.ismailov.cursach.dto.response.StationResponse;
import com.ismailov.cursach.service.StationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stations")
public class StationController {

    private final StationService stationService;

    public StationController(StationService stationService) {
        this.stationService = stationService;
    }

    @GetMapping
    public List<StationResponse> getAll() {
        return stationService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<StationResponse> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(stationService.getById(id));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public StationResponse create(@RequestBody StationRequest request) {
        return stationService.create(request);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StationResponse> update(@PathVariable Long id, @RequestBody StationRequest request) {
        try {
            return ResponseEntity.ok(stationService.update(id, request));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        try {
            stationService.delete(id);
            return ResponseEntity.ok("Станция успешно удалена");
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}