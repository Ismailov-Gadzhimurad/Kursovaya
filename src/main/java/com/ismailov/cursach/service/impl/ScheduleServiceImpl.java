package com.ismailov.cursach.service.impl;

import com.ismailov.cursach.dto.DtoConverter;
import com.ismailov.cursach.dto.request.ScheduleRequest;
import com.ismailov.cursach.dto.response.ScheduleResponse;
import com.ismailov.cursach.entity.Schedule;
import com.ismailov.cursach.repository.RouteRepository;
import com.ismailov.cursach.repository.ScheduleRepository;
import com.ismailov.cursach.repository.TicketRepository;
import com.ismailov.cursach.repository.TrainRepository;
import com.ismailov.cursach.service.ScheduleService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScheduleServiceImpl implements ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final TrainRepository trainRepository;
    private final RouteRepository routeRepository;
    private final TicketRepository ticketRepository;

    public ScheduleServiceImpl(ScheduleRepository scheduleRepository,
                               TrainRepository trainRepository,
                               RouteRepository routeRepository,
                               TicketRepository ticketRepository) {
        this.scheduleRepository = scheduleRepository;
        this.trainRepository = trainRepository;
        this.routeRepository = routeRepository;
        this.ticketRepository = ticketRepository;
    }

    @Override
    public List<ScheduleResponse> getAll() {
        return scheduleRepository.findAll().stream().map(DtoConverter::schedule).toList();
    }

    @Override
    public ScheduleResponse getById(Long id) {
        return DtoConverter.schedule(scheduleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Расписание не найдено")));
    }

    @Override
    public ScheduleResponse create(ScheduleRequest request) {
        if (!request.getArrivalTime().isAfter(request.getDepartureTime())) {
            throw new IllegalArgumentException("Время прибытия должно быть позже времени отправления");
        }
        Schedule s = new Schedule();
        s.setTrain(trainRepository.findById(request.getTrainId())
                .orElseThrow(() -> new IllegalArgumentException("Поезд не найден")));
        s.setRoute(routeRepository.findById(request.getRouteId())
                .orElseThrow(() -> new IllegalArgumentException("Маршрут не найден")));
        s.setDepartureTime(request.getDepartureTime());
        s.setArrivalTime(request.getArrivalTime());
        return DtoConverter.schedule(scheduleRepository.save(s));
    }

    @Override
    public ScheduleResponse update(Long id, ScheduleRequest request) {
        Schedule s = scheduleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Расписание не найдено"));
        if (!request.getArrivalTime().isAfter(request.getDepartureTime())) {
            throw new IllegalArgumentException("Время прибытия должно быть позже времени отправления");
        }
        s.setTrain(trainRepository.findById(request.getTrainId())
                .orElseThrow(() -> new IllegalArgumentException("Поезд не найден")));
        s.setRoute(routeRepository.findById(request.getRouteId())
                .orElseThrow(() -> new IllegalArgumentException("Маршрут не найден")));
        s.setDepartureTime(request.getDepartureTime());
        s.setArrivalTime(request.getArrivalTime());
        return DtoConverter.schedule(scheduleRepository.save(s));
    }

    @Override
    public void delete(Long id) {
        if (ticketRepository.existsByScheduleId(id)) {
            throw new IllegalStateException("Нельзя удалить расписание: на него есть билеты");
        }
        scheduleRepository.deleteById(id);
    }
}