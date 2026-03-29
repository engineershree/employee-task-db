package com.employee.taskmanagement.controller;

import com.employee.taskmanagement.dto.TaskRequest;
import com.employee.taskmanagement.dto.TaskResponse;
import com.employee.taskmanagement.security.JwtUtil;
import com.employee.taskmanagement.service.TaskService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@CrossOrigin(origins = "*")
public class TaskController {
    
    @Autowired
    private TaskService taskService;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody TaskRequest taskRequest, 
                                                  HttpServletRequest request) {
        Long employeeId = extractEmployeeId(request);
        TaskResponse response = taskService.createTask(taskRequest, employeeId);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks(HttpServletRequest request) {
        try {
            Long employeeId = extractEmployeeId(request);
            List<TaskResponse> tasks = taskService.getAllTasks(employeeId);
            return ResponseEntity.ok(tasks);
        } catch (Exception e) {
            throw e;
        }
    }
    
    @GetMapping("/paginated")
    public ResponseEntity<Page<TaskResponse>> getAllTasksPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir,
            HttpServletRequest request) {
        try {
            Long employeeId = extractEmployeeId(request);
            Sort.Direction direction = sortDir.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
            Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
            Page<TaskResponse> tasks = taskService.getAllTasksPaginated(employeeId, pageable);
            return ResponseEntity.ok(tasks);
        } catch (Exception e) {
            throw e;
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTaskById(@PathVariable Long id, HttpServletRequest request) {
        Long employeeId = extractEmployeeId(request);
        TaskResponse task = taskService.getTaskById(id, employeeId);
        return ResponseEntity.ok(task);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(@PathVariable Long id, 
                                                  @Valid @RequestBody TaskRequest taskRequest,
                                                  HttpServletRequest request) {
        Long employeeId = extractEmployeeId(request);
        TaskResponse response = taskService.updateTask(id, taskRequest, employeeId);
        return ResponseEntity.ok(response);
    }
    
    @PatchMapping("/{id}/status")
    public ResponseEntity<TaskResponse> updateTaskStatus(@PathVariable Long id, 
                                                         @RequestParam Long statusId,
                                                         HttpServletRequest request) {
        Long employeeId = extractEmployeeId(request);
        TaskResponse response = taskService.updateTaskStatus(id, statusId, employeeId);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id, HttpServletRequest request) {
        Long employeeId = extractEmployeeId(request);
        taskService.deleteTask(id, employeeId);
        return ResponseEntity.ok().build();
    }
    
    private Long extractEmployeeId(HttpServletRequest request) {
        String token = extractTokenFromRequest(request);
        return jwtUtil.extractUserId(token);
    }
    
    private String extractTokenFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        throw new RuntimeException("JWT token is missing");
    }
}
