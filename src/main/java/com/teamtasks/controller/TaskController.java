package com.teamtasks.controller;

import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import com.teamtasks.model.Task;
import com.teamtasks.repository.TaskRepository;
import java.util.List;

@Controller("/tasks")
public class TaskController {
    private final TaskRepository repository;

     public TaskController(TaskRepository repository) {
         this.repository = repository;
     }

     @Get
     public List<Task> findAll() {
          return repository.findAll();
     }
}
