package com.ismailov.cursach.service.impl;

import com.ismailov.cursach.dto.DtoConverter;
import com.ismailov.cursach.dto.request.TicketRequest;
import com.ismailov.cursach.dto.response.TicketResponse;
import com.ismailov.cursach.entity.Schedule;
import com.ismailov.cursach.entity.Ticket;
import com.ismailov.cursach.repository.ScheduleRepository;
import com.ismailov.cursach.repository.TicketRepository;
import com.ismailov.cursach.service.TicketService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;
    private final ScheduleRepository scheduleRepository;

    public TicketServiceImpl(TicketRepository ticketRepository, ScheduleRepository scheduleRepository) {
        this.ticketRepository = ticketRepository;
        this.scheduleRepository = scheduleRepository;
    }

    @Override
    public List<TicketResponse> getAll() {
        return ticketRepository.findAll().stream().map(DtoConverter::ticket).toList();
    }

    @Override
    public TicketResponse getById(Long id) {
        return DtoConverter.ticket(ticketRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Билет не найден")));
    }

    @Override
    public TicketResponse create(TicketRequest request) {
        Schedule schedule = scheduleRepository.findById(request.getScheduleId())
                .orElseThrow(() -> new IllegalArgumentException("Расписание не найдено"));

        int capacity = schedule.getTrain().getCapacity();
        if (request.getSeatNumber() < 1 || request.getSeatNumber() > capacity) {
            throw new IllegalArgumentException("Номер места вне диапазона 1.." + capacity);
        }

        List<Ticket> onSchedule = ticketRepository.findAll().stream()
                .filter(t -> t.getSchedule().getId().equals(schedule.getId()))
                .toList();

        long active = onSchedule.stream().filter(t -> "КУПЛЕН".equals(t.getStatus())).count();
        if (active >= capacity) {
            throw new IllegalStateException("Все места заняты");
        }
        boolean seatTaken = onSchedule.stream()
                .filter(t -> "КУПЛЕН".equals(t.getStatus()))
                .anyMatch(t -> t.getSeatNumber() == request.getSeatNumber());
        if (seatTaken) {
            throw new IllegalStateException("Место уже занято");
        }

        Ticket t = new Ticket();
        t.setPassengerName(request.getPassengerName());
        t.setSeatNumber(request.getSeatNumber());
        t.setStatus("КУПЛЕН");
        t.setSchedule(schedule);
        return DtoConverter.ticket(ticketRepository.save(t));
    }

    @Override
    public TicketResponse update(Long id, TicketRequest request) {
        Ticket t = ticketRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Билет не найден"));
        t.setPassengerName(request.getPassengerName());
        t.setSeatNumber(request.getSeatNumber());
        return DtoConverter.ticket(ticketRepository.save(t));
    }

    @Override
    public void delete(Long id) {
        Ticket t = ticketRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Билет не найден"));
        if ("КУПЛЕН".equals(t.getStatus())) {
            throw new IllegalStateException("Нельзя удалить купленный билет: сначала оформите возврат");
        }
        ticketRepository.deleteById(id);
    }

    @Override
    public TicketResponse returnTicket(Long id) {
        Ticket t = ticketRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Билет не найден"));
        if ("ВОЗВРАЩЕН".equals(t.getStatus())) {
            throw new IllegalStateException("Билет уже возвращён");
        }
        t.setStatus("ВОЗВРАЩЕН");
        return DtoConverter.ticket(ticketRepository.save(t));
    }
}