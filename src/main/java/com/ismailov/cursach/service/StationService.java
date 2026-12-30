package com.ismailov.cursach.service;

import com.ismailov.cursach.dto.request.StationRequest;
import com.ismailov.cursach.dto.response.StationResponse;
import java.util.List;

public interface StationService {
    List<StationResponse> getAll();
    StationResponse getById(Long id);
    StationResponse create(StationRequest request);
    StationResponse update(Long id, StationRequest request);
    void delete(Long id);
}