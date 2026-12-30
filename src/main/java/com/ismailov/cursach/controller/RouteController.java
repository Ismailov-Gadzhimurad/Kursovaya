package com.ismailov.cursach.controller;

import com.ismailov.cursach.dto.request.RouteRequest;
import com.ismailov.cursach.dto.response.RouteResponse;
import com.ismailov.cursach.service.RouteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/routes")
public class RouteController {

    private final RouteService routeService;

    public RouteController(RouteService routeService) {
        this.routeService = routeService;
    }

    @GetMapping
    public List<RouteResponse> getAll() {
        return routeService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RouteResponse> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(routeService.getById(id));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public RouteResponse create(@RequestBody RouteRequest request) {
        return routeService.create(request);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RouteResponse> update(@PathVariable Long id, @RequestBody RouteRequest request) {
        try {
            return ResponseEntity.ok(routeService.update(id, request));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        try {
            routeService.delete(id);
            return ResponseEntity.ok("Маршрут успешно удален");
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}