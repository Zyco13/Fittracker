package com.fittracker.Fittracker.controller;


import com.fittracker.Fittracker.model.Workout;
import com.fittracker.Fittracker.service.WorkoutService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workout")
@CrossOrigin(origins = "http://localhost:3000")
public class WorkoutController {

    private final WorkoutService workoutService;

    public WorkoutController(WorkoutService workoutService) {
        this.workoutService = workoutService;
    }

    @GetMapping("/user/{userId}")
    public List<Workout> getWorkout(@PathVariable Long userId) {
        return workoutService.getWorkoutsByUser(userId);
    }


    @PostMapping("/user/{userId}")
    public Workout addWorkout(@PathVariable Long userId, @RequestBody Workout workout) {
        return workoutService.createWorkout(userId, workout);
    }

    @DeleteMapping("/{id}")
    public void deleteWorkout(@PathVariable Long id) {
        workoutService.deleteWorkout(id);
    }



}
