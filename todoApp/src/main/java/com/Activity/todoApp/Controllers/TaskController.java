package com.Activity.todoApp.Controllers;


import com.Activity.todoApp.Entity.TaskEntity;
import com.Activity.todoApp.Services.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller

public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/")
    public String task(Model model){
        List<TaskEntity> tasks=taskService.getAllTask();
        model.addAttribute("tasks",tasks);
        return "tasks";
    }

    @PostMapping("/")
    public String addTask(@RequestParam String title){
        taskService.addTask(title);
        return "redirect:/";
    }

//    @DeleteMapping("/{id}")
//    public String deleteTask(@PathVariable Long id){
//        taskService.deleteTask(id);
//        return "redirect:/";
//    }

    @GetMapping("/{id}/delete")
    public String deleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
        return "redirect:/";
    }

    @GetMapping("/{id}/toggle")
    public String toggleTask(@PathVariable Long id){
        taskService.toggleTask(id);
        return "redirect:/";
    }

}
