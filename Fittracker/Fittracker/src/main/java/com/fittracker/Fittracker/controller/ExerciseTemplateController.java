package com.fittracker.Fittracker.controller;

import com.fittracker.Fittracker.model.ExerciseTemplate;
import com.fittracker.Fittracker.service.ExerciseTemplateService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@RestController
@RequestMapping("/api/templates")
@CrossOrigin(origins = "http://localhost:3000")
public class ExerciseTemplateController {

    private final ExerciseTemplateService exerciseTemplateService;

    public ExerciseTemplateController(ExerciseTemplateService exerciseTemplateService) {
        this.exerciseTemplateService = exerciseTemplateService;
    }

    @GetMapping
    public List<ExerciseTemplate> getAllTemplates() {
        return exerciseTemplateService.getAllTemplates();
    }
    @GetMapping("/muscle/{muscleGroup}")
    public List<ExerciseTemplate> getByMuscleGroup(@PathVariable String muscleGroup) {
        return exerciseTemplateService.getTemplatesByMuscleGroup(muscleGroup);
    }
}
