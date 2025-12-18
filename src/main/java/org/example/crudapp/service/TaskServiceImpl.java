package org.example.crudapp.service;

import org.example.crudapp.model.Task;
import org.example.crudapp.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Override
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public List<Task> getAllTasksSorted(String sortBy) {
        if (sortBy == null || sortBy.isEmpty()) {
            return taskRepository.findAll();
        }
        // Валидация поля для сортировки
        String[] allowedFields = {"title", "priority", "createdAt", "isCompleted"};
        boolean isValid = false;
        for (String field : allowedFields) {
            if (field.equals(sortBy)) {
                isValid = true;
                break;
            }
        }

        if (!isValid) {
            return taskRepository.findAll();
        }

        return taskRepository.findAllSorted(sortBy);
    }

    @Override
    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }

    @Override
    public Task updateTask(Long id, Task taskDetails) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));

        if (taskDetails.getTitle() != null) {
            task.setTitle(taskDetails.getTitle());
        }
        if (taskDetails.getDescription() != null) {
            task.setDescription(taskDetails.getDescription());
        }
        if (taskDetails.getPriority() != null) {
            task.setPriority(taskDetails.getPriority());
        }
        if (taskDetails.getIsCompleted() != null) {
            task.setIsCompleted(taskDetails.getIsCompleted());
        }

        return taskRepository.save(task);
    }

    @Override
    public void deleteTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
        taskRepository.delete(task);
    }

    @Override
    public List<Task> findByTitleContaining(String title) {
        return taskRepository.findByTitleContainingIgnoreCase(title);
    }

    @Override
    public List<Task> findByIsCompleted(Boolean isCompleted) {
        return taskRepository.findByIsCompleted(isCompleted);
    }

    @Override
    public List<Task> findByPriority(Task.Priority priority) {
        return taskRepository.findByPriority(priority);
    }
}