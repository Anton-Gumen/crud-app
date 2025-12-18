package org.example.crudapp.config;
import org.example.crudapp.model.Task;
import org.example.crudapp.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private TaskRepository taskRepository;

    @Override
    public void run(String... args) throws Exception {

        taskRepository.deleteAll();

        Task task1 = new Task(
                "Разработать REST API",
                "Создать RESTful API для управления задачами",
                Task.Priority.HIGH
        );

        Task task2 = new Task(
                "Написать документацию",
                "Документировать код и API endpoints",
                Task.Priority.MEDIUM
        );

        Task task3 = new Task(
                "Протестировать приложение",
                "Написать unit и integration тесты",
                Task.Priority.HIGH
        );

        Task task4 = new Task(
                "Изучить Spring Boot",
                "Пройти курс по Spring Boot",
                Task.Priority.LOW
        );

        Task task5 = new Task(
                "Настроить CI/CD",
                "Настроить автоматическое развертывание",
                Task.Priority.URGENT
        );
        task5.setIsCompleted(true);

        Task task6 = new Task(
                "Оптимизировать базу данных",
                "Создать индексы и оптимизировать запросы",
                Task.Priority.MEDIUM
        );

        taskRepository.save(task1);
        taskRepository.save(task2);
        taskRepository.save(task3);
        taskRepository.save(task4);
        taskRepository.save(task5);
        taskRepository.save(task6);

        System.out.println("Данные успешно инициализированы. Создано " + taskRepository.count() + " задач.");
    }
}