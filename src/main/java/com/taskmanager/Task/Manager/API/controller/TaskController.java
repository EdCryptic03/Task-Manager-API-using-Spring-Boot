package com.taskmanager.Task.Manager.API.controller;

import com.taskmanager.Task.Manager.API.entity.task;
import com.taskmanager.Task.Manager.API.service.TaskService;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    
    @Autowired
    private TaskService taskService;

    @GetMapping("/")
    public String home(){
        return "Task Manage API is working !";
    }

    @GetMapping("/health")
    public String check_health(){
        return "STATUS : OK";
    }

    @GetMapping
    public List<task> getallTasks(){
        return taskService.getAllTasks(); 
    }

    @GetMapping("/{id}")
    public ResponseEntity<task> getTaskById(@PathVariable Long id){
        return taskService.getTaskById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<task> createTask(@RequestBody task task){
        task createTask = taskService.CreateTask(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(createTask);
    }

    @PutMapping("/{id}")
    public ResponseEntity<task> updateTask(@PathVariable Long id, @RequestBody task task){
        try { 
            task updateTask = taskService.updateTask(id, task);
            return ResponseEntity.ok(updateTask);
        } catch(RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<task> deleteTask(@PathVariable Long id){
        try {
            taskService.DeleteTask(id);
            return ResponseEntity.noContent().build();
        } catch(RuntimeException e){
            return ResponseEntity.notFound().build();
        }
    }
}
