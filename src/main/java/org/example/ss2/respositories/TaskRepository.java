package org.example.ss2.respositories;

import org.example.ss2.models.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository {
    private List<Task> tasks = new ArrayList<>();
    public TaskRepository(){
        tasks.add(new Task(1L,"Task 1","Description 1","HIGH",2L));
        tasks.add(new Task(2L,"Task 2","Description 2","LOW",3L));
        tasks.add(new Task(3L,"Task 3","Description 3","HIGH",2L));
    }
    public List<Task> findAll(){
        return tasks;
    }
    public void save(Task task){
        tasks.add(task);
    }
}
