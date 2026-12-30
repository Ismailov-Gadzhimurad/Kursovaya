package com.ismailov.cursach.service;

import com.ismailov.cursach.dto.request.TicketRequest;
import com.ismailov.cursach.dto.response.TicketResponse;
import java.util.List;

public interface TicketService {
    List<TicketResponse> getAll();
    TicketResponse getById(Long id);
    TicketResponse create(TicketRequest request);
    TicketResponse update(Long id, TicketRequest request);
    void delete(Long id);
    TicketResponse returnTicket(Long id);
}