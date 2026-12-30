package com.ismailov.cursach.service;

import com.ismailov.cursach.dto.request.ScheduleRequest;
import com.ismailov.cursach.dto.response.ScheduleResponse;
import java.util.List;

public interface ScheduleService {
    List<ScheduleResponse> getAll();
    ScheduleResponse getById(Long id);
    ScheduleResponse create(ScheduleRequest request);
    ScheduleResponse update(Long id, ScheduleRequest request);
    void delete(Long id);
}
