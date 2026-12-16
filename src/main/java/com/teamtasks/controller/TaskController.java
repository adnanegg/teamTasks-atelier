package com.teamtasks.controller;

import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import com.teamtasks.model.Task;
import com.teamtasks.service.TaskService;
import java.util.List;

@Controller("/tasks")
public class TaskController {
    private final TaskService service;

     public TaskController(TaskService service) {
         this.service = service;
     }

     @Get
     public List<Task> findAll() {
          return service.findAll();
     }
}
