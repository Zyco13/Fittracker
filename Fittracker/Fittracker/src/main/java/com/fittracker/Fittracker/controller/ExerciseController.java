package com.fittracker.Fittracker.controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import com.fittracker.Fittracker.model.Exercise;
import com.fittracker.Fittracker.service.ExerciseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exercises")
@CrossOrigin(origins = "http://localhost:3000")
public class ExerciseController {
    private final ExerciseService exerciseService;

    public ExerciseController(ExerciseService exerciseService) {
        this.exerciseService = exerciseService;
    }

    @GetMapping("workout/{workoutId}")
    public List<Exercise> getAllExercises(@PathVariable Long workoutId) {
        return exerciseService.getExercisesByWorkout(workoutId);
    }

    @PostMapping("/workout/{workoutId}/template/{templateId}")
    public Exercise addExercise(@PathVariable Long workoutId, @PathVariable Long templateId, @RequestBody Exercise exercise) {
        return exerciseService.addExercise(workoutId, templateId, exercise);
    }
}
