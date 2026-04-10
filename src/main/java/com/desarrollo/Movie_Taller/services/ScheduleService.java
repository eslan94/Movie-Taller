package com.desarrollo.Movie_Taller.services;

import com.desarrollo.Movie_Taller.models.Schedule;
import com.desarrollo.Movie_Taller.repository.ScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScheduleService {

    @Autowired
    private ScheduleRepository scheduleRepository;

    public List<Schedule> findAll() {
        return scheduleRepository.findAll();
    }

    public Schedule findById(Long id) {
        return scheduleRepository.findById(id).orElse(null);
    }

    public Schedule save(Schedule showtime) {
        return scheduleRepository.save(showtime);
    }

    public void deleteById(Long id) {
        scheduleRepository.deleteById(id);
    }


    public boolean reservarAsientos(Long id, int cantidad) {
        Schedule schedule = findById(id);
        if (schedule != null && schedule.getAvailableSeats() >= cantidad) {
            schedule.setAvailableSeats(schedule.getAvailableSeats() - cantidad);
            scheduleRepository.save(schedule);
            return true;
        }
        return false;
    }
}
