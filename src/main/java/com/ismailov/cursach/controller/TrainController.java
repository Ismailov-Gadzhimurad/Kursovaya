package com.ismailov.cursach.controller;

import com.ismailov.cursach.dto.request.TrainRequest;
import com.ismailov.cursach.dto.response.TrainResponse;
import com.ismailov.cursach.service.TrainService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trains")
public class TrainController {

    private final TrainService trainService;

    public TrainController(TrainService trainService) {
        this.trainService = trainService;
    }

    @GetMapping
    public List<TrainResponse> getAll() {
        return trainService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrainResponse> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(trainService.getById(id));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public TrainResponse create(@RequestBody TrainRequest request) {
        return trainService.create(request);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrainResponse> update(@PathVariable Long id, @RequestBody TrainRequest request) {
        try {
            return ResponseEntity.ok(trainService.update(id, request));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        try {
            trainService.delete(id);
            return ResponseEntity.ok("Поезд успешно удален");
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}