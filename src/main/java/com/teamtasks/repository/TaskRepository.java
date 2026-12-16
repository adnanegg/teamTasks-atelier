package com.teamtasks.repository;

import com.teamtasks.model.Task;
import com.teamtasks.model.TaskStatus;

import io.micronaut.context.annotation.Bean;
import jakarta.inject.Singleton;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Singleton
public class TaskRepository {

    private final Map<Long, Task> tasks = new ConcurrentHashMap<>();
    // TODO: Initialiser le compteur après les ids des deux tâches de départ.

    public TaskRepository() {

        tasks.put(1L, new Task(
                1L,
                "Préparer la présentation",
                "Créer les diapositives",
                TaskStatus.TODO));

        tasks.put(2L, new Task(
                2L,
                "Développer l'API",
                "Créer les endpoints",
                TaskStatus.IN_PROGRESS));
    }

    public List<Task> findAll() {
        return List.copyOf(tasks.values());
    }

    public Task findById(Long id) {
        // TODO: Chercher la tâche dans la Map.
        throw new UnsupportedOperationException("À compléter");
    }

    public Task save(
            String title,
            String description,
            TaskStatus status) {
        // TODO: Allouer un id, stocker la nouvelle tâche et la retourner.
        throw new UnsupportedOperationException("À compléter");
    }

    public Task update(
            Long id,
            String title,
            String description,
            TaskStatus status) {
        // TODO: Remplacer la tâche si elle existe.
        throw new UnsupportedOperationException("À compléter");
    }
    public boolean delete(Long id) {
        // TODO: Supprimer la tâche et indiquer si elle existait.
        throw new UnsupportedOperationException("À compléter");
    }
}
