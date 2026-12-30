package com.ismailov.cursach.service.impl;

import com.ismailov.cursach.dto.DtoConverter;
import com.ismailov.cursach.dto.request.RouteRequest;
import com.ismailov.cursach.dto.response.RouteResponse;
import com.ismailov.cursach.entity.Route;
import com.ismailov.cursach.repository.RouteRepository;
import com.ismailov.cursach.repository.ScheduleRepository;
import com.ismailov.cursach.repository.StationRepository;
import com.ismailov.cursach.service.RouteService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RouteServiceImpl implements RouteService {

    private final RouteRepository routeRepository;
    private final StationRepository stationRepository;
    private final ScheduleRepository scheduleRepository;

    public RouteServiceImpl(RouteRepository routeRepository,
                            StationRepository stationRepository,
                            ScheduleRepository scheduleRepository) {
        this.routeRepository = routeRepository;
        this.stationRepository = stationRepository;
        this.scheduleRepository = scheduleRepository;
    }

    @Override
    public List<RouteResponse> getAll() {
        return routeRepository.findAll().stream().map(DtoConverter::route).toList();
    }

    @Override
    public RouteResponse getById(Long id) {
        return DtoConverter.route(routeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Маршрут не найден")));
    }

    @Override
    public RouteResponse create(RouteRequest request) {
        if (request.getDepartureStationId().equals(request.getArrivalStationId())) {
            throw new IllegalArgumentException("Станции отправления и прибытия не должны совпадать");
        }
        if (request.getDistanceKm() <= 0) {
            throw new IllegalArgumentException("Дистанция должна быть больше 0");
        }
        Route route = new Route();
        route.setDepartureStation(stationRepository.findById(request.getDepartureStationId())
                .orElseThrow(() -> new IllegalArgumentException("Станция отправления не найдена")));
        route.setArrivalStation(stationRepository.findById(request.getArrivalStationId())
                .orElseThrow(() -> new IllegalArgumentException("Станция прибытия не найдена")));
        route.setDistanceKm(request.getDistanceKm());
        return DtoConverter.route(routeRepository.save(route));
    }

    @Override
    public RouteResponse update(Long id, RouteRequest request) {
        Route route = routeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Маршрут не найден"));
        if (request.getDepartureStationId().equals(request.getArrivalStationId())) {
            throw new IllegalArgumentException("Станции отправления и прибытия не должны совпадать");
        }
        route.setDepartureStation(stationRepository.findById(request.getDepartureStationId())
                .orElseThrow(() -> new IllegalArgumentException("Станция отправления не найдена")));
        route.setArrivalStation(stationRepository.findById(request.getArrivalStationId())
                .orElseThrow(() -> new IllegalArgumentException("Станция прибытия не найдена")));
        route.setDistanceKm(request.getDistanceKm());
        return DtoConverter.route(routeRepository.save(route));
    }

    @Override
    public void delete(Long id) {
        if (scheduleRepository.existsByRouteId(id)) {
            throw new IllegalStateException("Нельзя удалить маршрут: он используется в расписании");
        }
        routeRepository.deleteById(id);
    }
}