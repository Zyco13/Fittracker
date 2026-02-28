package com.fittracker.Fittracker.service;


import com.fittracker.Fittracker.model.Exercise;
import com.fittracker.Fittracker.model.ExerciseTemplate;
import com.fittracker.Fittracker.model.Workout;
import com.fittracker.Fittracker.repository.ExerciseRepository;
import com.fittracker.Fittracker.repository.ExerciseTemplateRepository;
import com.fittracker.Fittracker.repository.WorkoutRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExerciseService {

    private final ExerciseRepository exerciseRepository;
    private final WorkoutRepository workoutRepository;
    private final ExerciseTemplateRepository exerciseTemplateRepository;

    public ExerciseService(ExerciseRepository exerciseRepository, WorkoutRepository workoutRepository, ExerciseTemplateRepository exerciseTemplateRepository) {
        this.exerciseRepository = exerciseRepository;
        this.workoutRepository = workoutRepository;
        this.exerciseTemplateRepository = exerciseTemplateRepository;
    }


    public List<Exercise> getExercisesByWorkout(Long workoutId) {
        return exerciseRepository.findByWorkoutId(workoutId);
    }

    public Exercise addExercise(Long workoutId, Long templateId, Exercise exercise) {
        Workout workout = workoutRepository.findById(workoutId)
                .orElseThrow(() -> new RuntimeException("Workout not found"));

        ExerciseTemplate template = exerciseTemplateRepository.findById(templateId)
                .orElseThrow(() -> new RuntimeException("Template not found"));
        exercise.setWorkout(workout);
        exercise.setExerciseTemplate(template);
        return exerciseRepository.save(exercise);
    }

}
