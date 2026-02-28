package com.fittracker.Fittracker.service;


import com.fittracker.Fittracker.model.ExerciseTemplate;
import com.fittracker.Fittracker.repository.ExerciseTemplateRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExerciseTemplateService {

    private final ExerciseTemplateRepository exerciseTemplateRepository;

    public ExerciseTemplateService(ExerciseTemplateRepository exerciseTemplateRepository) {
        this.exerciseTemplateRepository = exerciseTemplateRepository;
    }


    public List<ExerciseTemplate> getAllTemplates() {
        return exerciseTemplateRepository.findAll();
    }

    public List<ExerciseTemplate> getTemplatesByMuscleGroup(String muscleGroup) {
        return exerciseTemplateRepository.findByMuscleGroup(muscleGroup);
    }
}
