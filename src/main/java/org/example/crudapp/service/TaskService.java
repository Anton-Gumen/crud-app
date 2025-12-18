package org.example.crudapp.service;
import org.example.crudapp.model.Task;

import java.util.List;
import java.util.Optional;

public interface TaskService {

    Task createTask(Task task);
    List<Task> getAllTasks();
    List<Task> getAllTasksSorted(String sortBy);
    Optional<Task> getTaskById(Long id);
    Task updateTask(Long id, Task taskDetails);
    void deleteTask(Long id);
    List<Task> findByTitleContaining(String title);
    List<Task> findByIsCompleted(Boolean isCompleted);
    List<Task> findByPriority(Task.Priority priority);
}