package org.example.ss2.respositories;

import org.example.ss2.models.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository {
    private List<Task> tasks = new ArrayList<>();
    public TaskRepository(){
        tasks.add(new Task(1L, "HIGH", "admin_kien", "Init Spring Boot project", "Setup Project"));
        tasks.add(new Task(2L, "HIGH", "dev_nam", "Create User and Task entity", "Create Models"));
        tasks.add(new Task(3L, "MEDIUM", "admin_kien", "Design ERD for project", "Design DB"));
        tasks.add(new Task(4L, "LOW", "dev_nam", "Implement hardcoded data", "Write Repositories"));
        tasks.add(new Task(5L, "HIGH", "dev_nam", "Write business logic", "Implement Services"));
        tasks.add(new Task(6L, "MEDIUM", "dev_nam", "Define API endpoints", "Create Controllers"));
        tasks.add(new Task(7L, "LOW", "qa_lan", "Write JUnit tests", "Unit Testing"));
        tasks.add(new Task(8L, "MEDIUM", "qa_lan", "Test API flows", "Integration Testing"));
        tasks.add(new Task(9L, "HIGH", "admin_kien", "Deploy to development server", "Deploy to Dev"));
        tasks.add(new Task(10L, "MEDIUM", "admin_kien", "Peer review for PRs", "Review Code"));
    }
    public List<Task> findAll(){
        return tasks;
    }
}
