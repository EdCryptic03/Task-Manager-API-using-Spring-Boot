package com.taskmanager.Task.Manager.API.repository;

import com.taskmanager.Task.Manager.API.entity.task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface TaskRepository extends JpaRepository<task, Long>{
    // Custom methods for later
}
