package com.taskmanager.Task.Manager.API.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class HomeController {
    @GetMapping("/")
    public String home(){
        return "Task manager API is working , now go to /api/tasks";
    }

    @GetMapping("/health")
    public String check_health(){
        return "STATUS : OK";
    }
}
