package com.sb.task.service.impl;

import com.sb.task.dto.CreateTaskRequest;
import com.sb.task.dto.TaskResponse;
import com.sb.task.entity.Task;
import com.sb.task.exception.TaskNotFoundException;
import com.sb.task.mapper.TaskMapper;
import com.sb.task.repository.TaskRepository;
import com.sb.task.service.TaskService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    //Inyeccion del repositorio
    //@Autowired
    //private TaskRepository taskRepository;

    //Inyeccion de dependencias por constructor
    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }
    //

    @Override
    public List<TaskResponse> findAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map(TaskMapper::toResponse)
                .toList();
    }

    @Override
    public TaskResponse findTaskById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with id: "+ id));
        return TaskMapper.toResponse(task);
    }

    @Override
    public TaskResponse createTask(CreateTaskRequest request) {
        Task task = TaskMapper.toEntity(request);
        Task savedTask = taskRepository.save(task);
        return TaskMapper.toResponse(savedTask);
    }

    @Override
    public TaskResponse updateTask(Long id, CreateTaskRequest createTaskRequest) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with id: "+ id));

        task.setTitle(createTaskRequest.getTitle());
        task.setDescription(createTaskRequest.getDescription());
        task.setTaskStatus(createTaskRequest.getTaskStatus());

        Task updatedTask = taskRepository.save(task);
        return TaskMapper.toResponse(updatedTask);
    }

    @Override
    public void deleteTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with id: " + id));
        taskRepository.delete(task);
    }
}
