package com.desarrollo.Movie_Taller.repository;

import com.desarrollo.Movie_Taller.models.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
}
