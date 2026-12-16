package com.teamtasks.controller;

import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import com.teamtasks.model.Task;
import java.util.List;

@Controller("/tasks")
public class TaskController {
    @Get
    public List<Task> findAll() {
         return List.of(
             new Task(1L, "Préparer la présentation",
                 "Créer les diapositives", "TODO"),
             new Task(2L, "Développer l'API",
                 "Créer les endpoints", "IN_PROGRESS")
         );
    }
}
