package com.sb.task.service;

import com.sb.task.dto.CreateTaskRequest;
import com.sb.task.dto.TaskResponse;


import java.util.List;

public interface TaskService {

    List<TaskResponse> findAllTasks();

    TaskResponse findTaskById(Long id);

    TaskResponse createTask(CreateTaskRequest createTaskRequest);

    TaskResponse updateTask(Long id, CreateTaskRequest createTaskRequest);

    void deleteTask(Long id);
}
