package com.teamtasks;


import io.micronaut.http.annotation.*;

@Controller("/hello")
public class TeamTasksController {

    @Get(uri="/", produces="text/plain")
    public String index() {
        return "Bienvenue dans TeamTasks !";
    }
}