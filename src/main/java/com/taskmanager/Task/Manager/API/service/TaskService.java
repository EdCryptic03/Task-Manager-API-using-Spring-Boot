package com.taskmanager.Task.Manager.API.service;

import com.taskmanager.Task.Manager.API.entity.task;
import com.taskmanager.Task.Manager.API.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    
    @Autowired
    private TaskRepository taskRepository;

    public List<task> getAllTasks(){
        return taskRepository.findAll();
    }

    public Optional<task> getTaskById(Long id){
        return taskRepository.findById(id);
    }

    public task CreateTask(task task){
        return taskRepository.save(task);
    }

    public task updateTask(Long id, task taskDetails){
        task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
        task.setTitle(taskDetails.getTitle());
        task.setDescription(taskDetails.getDescription());
        task.setStatus(taskDetails.getStatus());
        task.setDueDate(taskDetails.getDueDate());

        return taskRepository.save(task);
    }

    public void DeleteTask(Long id) {
        task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
        taskRepository.delete(task);
    }
}
