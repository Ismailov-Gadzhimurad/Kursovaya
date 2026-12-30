package com.ismailov.cursach.repository;

import com.ismailov.cursach.entity.Station;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StationRepository extends JpaRepository<Station, Long> {
}