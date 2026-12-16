package com.teamtasks.repository;

import com.teamtasks.model.Task;
import com.teamtasks.model.TaskStatus;
import jakarta.inject.Singleton;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Singleton
public class TaskRepository {
    private final Map<Long, Task> tasks =
        new ConcurrentHashMap<>();

     public TaskRepository() {
         tasks.put(1L, new Task(1L, "Préparer la présentation",
             "Créer les diapositives", TaskStatus.TODO));
         tasks.put(2L, new Task(2L, "Développer l'API",
             "Créer les endpoints", TaskStatus.IN_PROGRESS));
     }

     public List<Task> findAll() {
         return List.copyOf(tasks.values());
     }
}
