package com.ismailov.cursach.service;

import com.ismailov.cursach.dto.request.TrainRequest;
import com.ismailov.cursach.dto.response.TrainResponse;
import java.util.List;

public interface TrainService {
    List<TrainResponse> getAll();
    TrainResponse getById(Long id);
    TrainResponse create(TrainRequest request);
    TrainResponse update(Long id, TrainRequest request);
    void delete(Long id);
}