package com.desarrollo.Movie_Taller.repository;

import com.desarrollo.Movie_Taller.models.Movies;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MoviesRepository extends JpaRepository<Movies, Long> {
}
