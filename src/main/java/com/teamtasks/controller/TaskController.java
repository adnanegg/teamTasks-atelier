package com.teamtasks.controller;

import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import com.teamtasks.model.Task;
import com.teamtasks.service.TaskService;
import java.util.List;

@Controller("/tasks")
public class TaskController {
    // TODO: Injecter TaskService par constructeur et lui déléguer GET /tasks.
}
