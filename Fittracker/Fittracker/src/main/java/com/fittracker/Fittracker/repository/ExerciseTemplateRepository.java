package com.fittracker.Fittracker.repository;


import com.fittracker.Fittracker.model.ExerciseTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExerciseTemplateRepository extends JpaRepository<ExerciseTemplate, Long> {
    List<ExerciseTemplate> findByMuscleGroup(String muscleGroup);
}
