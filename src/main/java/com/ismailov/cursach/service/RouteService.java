package com.ismailov.cursach.service;

import com.ismailov.cursach.dto.request.RouteRequest;
import com.ismailov.cursach.dto.response.RouteResponse;
import java.util.List;

public interface RouteService {
    List<RouteResponse> getAll();
    RouteResponse getById(Long id);
    RouteResponse create(RouteRequest request);
    RouteResponse update(Long id, RouteRequest request);
    void delete(Long id);
}