package com.ismailov.cursach.repository;

import com.ismailov.cursach.entity.Train;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrainRepository extends JpaRepository<Train, Long> {
}
