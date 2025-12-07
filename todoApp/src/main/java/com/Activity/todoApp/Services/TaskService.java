package com.Activity.todoApp.Services;


import com.Activity.todoApp.Entity.TaskEntity;
import com.Activity.todoApp.Repository.TaskRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }
    public  List<TaskEntity> getAllTask() {
       return taskRepository.findAll();
    }

    public void addTask(String title) {
        TaskEntity task = new TaskEntity();
        task.setTitle(title);
        task.setCompleted(false);
        taskRepository.save(task);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    public void toggleTask(Long id) {
        TaskEntity task=taskRepository.findById(id).
        orElseThrow(()->new IllegalArgumentException("Invalid Id"));
        task.setCompleted(!task.isCompleted());
        taskRepository.save(task);

    }
}
