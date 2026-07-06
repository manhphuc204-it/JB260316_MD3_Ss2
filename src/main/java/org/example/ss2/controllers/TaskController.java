package org.example.ss2.controllers;

import org.example.ss2.models.Task;
import org.example.ss2.services.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService;
    @Autowired

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }
    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks(
            @RequestParam(required = false) String search){
        List<Task> tasks = taskService.findAllTask();

        if (search != null && !search.isBlank()) {
            tasks = tasks.stream()
                    .filter(task -> task.getTitle()
                            .toLowerCase()
                            .contains(search.toLowerCase()))
                    .toList();
        }

        return ResponseEntity.ok(tasks);
    }
    @PostMapping
    public ResponseEntity<?> createTask(@RequestBody Task newTask){
        boolean result = taskService.saveTask(newTask);

        if (result){
            return ResponseEntity.status(HttpStatus.OK).body(newTask);
        }
        return ResponseEntity.badRequest().body("Khong ton tai nguoi dung duoc gan");
    }

}
