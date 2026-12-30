package com.ismailov.cursach.service.impl;

import com.ismailov.cursach.dto.DtoConverter;
import com.ismailov.cursach.dto.request.StationRequest;
import com.ismailov.cursach.dto.response.StationResponse;
import com.ismailov.cursach.entity.Station;
import com.ismailov.cursach.repository.RouteRepository;
import com.ismailov.cursach.repository.StationRepository;
import com.ismailov.cursach.service.StationService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StationServiceImpl implements StationService {

    private final StationRepository stationRepository;
    private final RouteRepository routeRepository;

    public StationServiceImpl(StationRepository stationRepository, RouteRepository routeRepository) {
        this.stationRepository = stationRepository;
        this.routeRepository = routeRepository;
    }

    @Override
    public List<StationResponse> getAll() {
        return stationRepository.findAll().stream().map(DtoConverter::station).toList();
    }

    @Override
    public StationResponse getById(Long id) {
        return DtoConverter.station(stationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Станция не найдена")));
    }

    @Override
    public StationResponse create(StationRequest request) {
        Station s = new Station();
        s.setName(request.getName());
        s.setCity(request.getCity());
        return DtoConverter.station(stationRepository.save(s));
    }

    @Override
    public StationResponse update(Long id, StationRequest request) {
        Station s = stationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Станция не найдена"));
        s.setName(request.getName());
        s.setCity(request.getCity());
        return DtoConverter.station(stationRepository.save(s));
    }

    @Override
    public void delete(Long id) {
        boolean used = routeRepository.existsByDepartureStationIdOrArrivalStationId(id, id);
        if (used) {
            throw new IllegalStateException("Нельзя удалить станцию: она используется в маршруте");
        }
        stationRepository.deleteById(id);
    }
}