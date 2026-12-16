package com.teamtasks.controller;

import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import java.util.List;

@Controller("/tasks")
public class TaskController {
    @Get
    public List<String> findAll() {
         return List.of(
             "Préparer la présentation",
             "Développer l'API",
             "Tester les endpoints"
         );
    }
}
