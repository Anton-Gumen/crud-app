package org.example.crudapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class CrudAppApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(CrudAppApplication.class, args);
    }
    
    @GetMapping("/")
    public String home() {
        return "<h1>Task CRUD Application</h1>" +
               "<p>Application is running! Time: " + java.time.LocalDateTime.now() + "</p>" +
               "<h3>API Endpoints:</h3>" +
               "<ul>" +
               "<li><a href='/api/tasks'>GET /api/tasks</a> - Get all tasks</li>" +
               "<li><a href='/api/tasks/1'>GET /api/tasks/1</a> - Get task by ID (example)</li>" +
               "<li><a href='/api/health'>GET /api/health</a> - Health check</li>" +
               "<li><a href='/h2-console'>H2 Database Console</a> (JDBC URL: jdbc:h2:mem:taskdb)</li>" +
               "</ul>" +
               "<h3>Use Postman for:</h3>" +
               "<ul>" +
               "<li>POST /api/tasks - Create task</li>" +
               "<li>PUT /api/tasks/{id} - Update task</li>" +
               "<li>DELETE /api/tasks/{id} - Delete task</li>" +
               "</ul>";
    }
    
    @GetMapping("/api/health")
    public String health() {
        return "{\"status\":\"UP\",\"service\":\"crud-app\",\"timestamp\":\"" + java.time.LocalDateTime.now() + "\"}";
    }
}