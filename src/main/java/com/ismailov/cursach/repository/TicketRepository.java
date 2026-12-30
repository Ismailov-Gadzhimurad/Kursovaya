package com.ismailov.cursach.repository;

import com.ismailov.cursach.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    boolean existsByScheduleId(Long id);
}
