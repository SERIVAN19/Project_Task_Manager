package com.sb.task.dto;

import com.sb.task.entity.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
//DTO de salida
public class TaskResponse {

    private Long id;
    private String title;
    private String description;
    private TaskStatus taskStatus;
    private LocalDateTime fechaCreacion;
}
