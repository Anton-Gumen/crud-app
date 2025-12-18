package org.example.crudapp.repository;

import org.example.crudapp.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByTitleContainingIgnoreCase(String title);

    List<Task> findByIsCompleted(Boolean isCompleted);

    List<Task> findByPriority(Task.Priority priority);

    List<Task> findByPriorityAndIsCompleted(Task.Priority priority, Boolean isCompleted);

    @Query("SELECT t FROM Task t ORDER BY " +
            "CASE WHEN :sortBy = 'title' THEN t.title END, " +
            "CASE WHEN :sortBy = 'priority' THEN t.priority END, " +
            "CASE WHEN :sortBy = 'createdAt' THEN t.createdAt END, " +
            "CASE WHEN :sortBy = 'isCompleted' THEN t.isCompleted END")
    List<Task> findAllSorted(@Param("sortBy") String sortBy);
}