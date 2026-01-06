package com.taskmanager.Task.Manager.API.entity;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder


// Adding annotations here
@Entity
@Table(name="tasks")
public class task {
    // Adding values here    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 100)
    private String title;
    @Column(length = 500)
    private String description;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TaskStatus status = TaskStatus.PENDING; // Default value
    @Column(name = "due_Date")
    private LocalDateTime dueDate;
    @CreationTimestamp
    @Column(name = "created_At")
    private LocalDateTime createdAt;
    @UpdateTimestamp
    @Column(name = "updated_At")
    private LocalDateTime updatedAt;
}
