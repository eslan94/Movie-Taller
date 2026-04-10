package com.desarrollo.Movie_Taller.services;

import com.desarrollo.Movie_Taller.models.Movies;
import com.desarrollo.Movie_Taller.repository.MoviesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MoviesService {

    @Autowired
    private MoviesRepository moviesRepository;

    public List<Movies> findAll() {
        return moviesRepository.findAll();
    }

    public Movies findById(Long id) {
        return moviesRepository.findById(id).orElse(null);
    }

    public Movies save(Movies movie) {
        return moviesRepository.save(movie);
    }

    public void deleteById(Long id) {
        moviesRepository.deleteById(id);
    }
}
