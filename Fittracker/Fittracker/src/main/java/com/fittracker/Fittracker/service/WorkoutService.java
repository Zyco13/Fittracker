package com.fittracker.Fittracker.service;

import com.fittracker.Fittracker.model.User;
import com.fittracker.Fittracker.model.Workout;
import com.fittracker.Fittracker.repository.UserRepository;
import com.fittracker.Fittracker.repository.WorkoutRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class WorkoutService {

    private final WorkoutRepository workoutRepository;
    private final UserRepository userRepository;


    public WorkoutService(WorkoutRepository workoutRepository, UserRepository userRepository) {
        this.workoutRepository = workoutRepository;
        this.userRepository = userRepository;
    }

    public List<Workout> getWorkoutsByUser(Long userId) {
        return workoutRepository.findByUserId(userId);
    }

    public Workout createWorkout(Long userId, Workout workout) {
       User user = userRepository.findById(userId)
               .orElseThrow(() -> new RuntimeException("User Not Found"));
       workout.setUser(user);
       workout.setDate(LocalDate.now());
       return workoutRepository.save(workout);
    }

    public void deleteWorkout(Long id) {
        workoutRepository.deleteById(id);
    }
}
