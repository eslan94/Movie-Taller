package com.desarrollo.Movie_Taller.services;

import com.desarrollo.Movie_Taller.models.TicketType;
import com.desarrollo.Movie_Taller.repository.TicketTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketTypeService {

    @Autowired
    private TicketTypeRepository ticketTypeRepository;

    public List<TicketType> findAll() {
        return ticketTypeRepository.findAll();
    }

    public TicketType findById(Long id) {
        return ticketTypeRepository.findById(id).orElse(null);
    }

    public TicketType save(TicketType ticketType) {
        return ticketTypeRepository.save(ticketType);
    }
}
