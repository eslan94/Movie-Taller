package com.desarrollo.Movie_Taller.services;

import com.desarrollo.Movie_Taller.models.Classification;
import com.desarrollo.Movie_Taller.repository.ClassificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassificationService {

    @Autowired
    private ClassificationRepository classificationRepository;

    public List<Classification> findAll() {
        return classificationRepository.findAll();
    }

    public Classification findById(Long id){
        return classificationRepository.findById(id).orElse(null);
    }

    public Classification save(Classification classification){
        return classificationRepository.save(classification);
    }
}
