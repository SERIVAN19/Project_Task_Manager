package com.sb.task.controller;

import com.sb.task.dto.CreateTaskRequest;
import com.sb.task.dto.TaskResponse;
import com.sb.task.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@Tag(name = "Task API", description = "API para gestión de tareas")//Documentación OpenApi
public class TaskController {

    private final TaskService taskService;

    //Inyeccion del service por constructor
    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    @Operation(summary = "Obtener todas las tareas")//Documentación OpenApi
    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks() {
        List<TaskResponse> tasks = taskService.findAllTasks();
        return ResponseEntity.ok(tasks);
    }

    @Operation(summary = "Obtener tarea por Id")//Documentación OpenApi
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTaskById(@PathVariable Long id){
        TaskResponse response = taskService.findTaskById(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Crear una nueva tarea")//Documentación OpenApi
    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody CreateTaskRequest createTaskRequest){
        TaskResponse response = taskService.createTask(createTaskRequest);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Operation(summary = "Actualizar tarea")//Documentación OpenApi
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody CreateTaskRequest createTaskRequest){
        TaskResponse response = taskService.updateTask(id,createTaskRequest);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Eliminar tarea")//Documentación OpenApi
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

}
