package com.teamtasks.controller;

import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import com.teamtasks.model.Task;
import com.teamtasks.repository.TaskRepository;
import java.util.List;

@Controller("/tasks")
public class TaskController {
    // TODO: Injecter TaskRepository par constructeur et lui déléguer GET /tasks.
}
