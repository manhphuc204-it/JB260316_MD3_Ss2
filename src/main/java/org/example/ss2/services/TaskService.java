package org.example.ss2.services;

import org.example.ss2.models.Task;
import org.example.ss2.models.User;
import org.example.ss2.respositories.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    private final UserService userService;

    @Autowired
    public TaskService(TaskRepository taskRepository, UserService userService) {
        this.taskRepository = taskRepository;
        this.userService = userService;
    }

    public List<Task> findAllTask(){
        return taskRepository.findAll();
    }
    public boolean saveTask(Task task){
        User user = userService.findUserById(task.getAssignedTo());
        if (user == null){
            return false;
        }
        taskRepository.save(task);
        return true;
    }
}
