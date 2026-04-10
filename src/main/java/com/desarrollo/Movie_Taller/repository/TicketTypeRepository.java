package com.desarrollo.Movie_Taller.repository;

import com.desarrollo.Movie_Taller.models.TicketType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TicketTypeRepository extends JpaRepository<TicketType, Long> {
}
