package com.ismailov.cursach.repository;

import com.ismailov.cursach.entity.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    boolean existsByRouteId(Long id);

    boolean existsByTrainId(Long id);
}
