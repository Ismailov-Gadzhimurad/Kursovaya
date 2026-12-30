package com.ismailov.cursach.service.impl;

import com.ismailov.cursach.dto.DtoConverter;
import com.ismailov.cursach.dto.request.TrainRequest;
import com.ismailov.cursach.dto.response.TrainResponse;
import com.ismailov.cursach.entity.Train;
import com.ismailov.cursach.repository.ScheduleRepository;
import com.ismailov.cursach.repository.TrainRepository;
import com.ismailov.cursach.service.TrainService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainServiceImpl implements TrainService {

    private final TrainRepository trainRepository;
    private final ScheduleRepository scheduleRepository;

    public TrainServiceImpl(TrainRepository trainRepository, ScheduleRepository scheduleRepository) {
        this.trainRepository = trainRepository;
        this.scheduleRepository = scheduleRepository;
    }

    @Override
    public List<TrainResponse> getAll() {
        return trainRepository.findAll().stream().map(DtoConverter::train).toList();
    }

    @Override
    public TrainResponse getById(Long id) {
        return DtoConverter.train(trainRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Поезд не найден")));
    }

    @Override
    public TrainResponse create(TrainRequest request) {
        if (request.getCapacity() <= 0) {
            throw new IllegalArgumentException("Вместимость должна быть больше 0");
        }
        Train t = new Train();
        t.setTrainNumber(request.getTrainNumber());
        t.setTrainType(request.getTrainType());
        t.setCapacity(request.getCapacity());
        return DtoConverter.train(trainRepository.save(t));
    }

    @Override
    public TrainResponse update(Long id, TrainRequest request) {
        Train t = trainRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Поезд не найден"));
        if (request.getCapacity() <= 0) {
            throw new IllegalArgumentException("Вместимость должна быть больше 0");
        }
        t.setTrainNumber(request.getTrainNumber());
        t.setTrainType(request.getTrainType());
        t.setCapacity(request.getCapacity());
        return DtoConverter.train(trainRepository.save(t));
    }

    @Override
    public void delete(Long id) {
        if (scheduleRepository.existsByTrainId(id)) {
            throw new IllegalStateException("Нельзя удалить поезд: он используется в расписании");
        }
        trainRepository.deleteById(id);
    }
}