package com.teamtasks.service;

import com.teamtasks.model.Task;
import com.teamtasks.repository.TaskRepository;
import jakarta.inject.Singleton;
import java.util.Comparator;
import java.util.List;

@Singleton
public class TaskService {
    private final TaskRepository repository;

     public TaskService(TaskRepository repository) {
         this.repository = repository;
     }

     public List<Task> findAll() {
         return repository.findAll().stream()
             .sorted(Comparator.comparing(Task::id))
             .toList();
     }
}
