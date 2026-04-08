package com.sb.task.mapper;

import com.sb.task.dto.CreateTaskRequest;
import com.sb.task.dto.TaskResponse;
import com.sb.task.entity.Task;

public class TaskMapper {

    //Recibe un DTO CreateTaskRequest y retorna una Entidad
    public static Task toEntity(CreateTaskRequest request){
        Task task = new Task();

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setTaskStatus(request.getTaskStatus());

        return task;
    }

    //Recibe una entidad y retorna un DTO TaskResponse
    public static TaskResponse toResponse(Task task){

        TaskResponse response = new TaskResponse();

        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setTaskStatus(task.getTaskStatus());
        response.setFechaCreacion(task.getCreatedAt());

        return response;
    }
}
