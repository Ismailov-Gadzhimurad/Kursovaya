package com.ismailov.cursach.repository;

import com.ismailov.cursach.entity.Route;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RouteRepository extends JpaRepository<Route, Long> {
    boolean existsByDepartureStationIdOrArrivalStationId(Long id, Long id1);
}
