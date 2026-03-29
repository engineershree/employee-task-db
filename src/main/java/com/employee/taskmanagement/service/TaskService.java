package com.employee.taskmanagement.service;

import com.employee.taskmanagement.dto.TaskRequest;
import com.employee.taskmanagement.dto.TaskResponse;
import com.employee.taskmanagement.entity.*;
import com.employee.taskmanagement.exception.AccessDeniedException;
import com.employee.taskmanagement.exception.EntityNotFoundException;
import com.employee.taskmanagement.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class TaskService {
    
    @Autowired
    private TaskRepository taskRepository;
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private ProjectRepository projectRepository;
    
    @Autowired
    private ModuleRepository moduleRepository;
    
    @Autowired
    private PriorityRepository priorityRepository;
    
    @Autowired
    private StatusRepository statusRepository;
    
    @Autowired
    private ActivityLogService activityLogService;
    
    public TaskResponse createTask(TaskRequest taskRequest, Long createdByEmployeeId) {
        Employee createdBy = employeeRepository.findById(createdByEmployeeId)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found"));
        
        // Role-based task creation logic
        if (createdBy.getRole() != Role.ADMIN) {
            // Employees can only create tasks for themselves
            if (!createdByEmployeeId.equals(taskRequest.getEmployeeAssignedToId())) {
                throw new AccessDeniedException("Employees can only create tasks for themselves");
            }
            // Automatically set assignedBy to the employee creating the task
            taskRequest.setAssignedById(createdByEmployeeId);
        }
        
        Task task = convertToEntity(taskRequest);
        task.setCreatedAt(LocalDateTime.now());
        task.setDelayFlag(false);
        task.setDeleted(false);
        
        Task savedTask = taskRepository.save(task);
        
        // Log activity
        activityLogService.logActivity(createdBy, savedTask, ActionType.CREATE, 
                "Task created: " + savedTask.getTitle());
        
        return convertToResponse(savedTask);
    }
    
    public TaskResponse updateTask(Long taskId, TaskRequest taskRequest, Long updatedByEmployeeId) {
        Task task = getTaskById(taskId);
        Employee updatedBy = employeeRepository.findById(updatedByEmployeeId)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found"));
        
        // Check access permissions
        if (!canAccessTask(updatedByEmployeeId, task.getEmployeeAssignedTo().getId())) {
            throw new AccessDeniedException("Access denied");
        }
        
        // Employees can only update certain fields
        if (updatedBy.getRole() != Role.ADMIN) {
            // Employees can only update status, remarks, actual hours
            if (taskRequest.getStatusId() != null) {
                Status newStatus = statusRepository.findById(taskRequest.getStatusId())
                        .orElseThrow(() -> new EntityNotFoundException("Status not found"));
                Status oldStatus = task.getStatus();
                task.setStatus(newStatus);
                
                // Log status change
                if (!oldStatus.getId().equals(newStatus.getId())) {
                    activityLogService.logActivity(updatedBy, task, ActionType.STATUS_CHANGE,
                            "Status changed from " + oldStatus.getName() + " to " + newStatus.getName());
                }
            }
            
            if (taskRequest.getRemarks() != null) {
                task.setRemarks(taskRequest.getRemarks());
            }
            
            if (taskRequest.getActualHours() != null) {
                task.setActualHours(taskRequest.getActualHours());
            }
        } else {
            // Admin can update all fields
            updateTaskFields(task, taskRequest);
            activityLogService.logActivity(updatedBy, task, ActionType.UPDATE,
                    "Task updated: " + task.getTitle());
        }
        
        // Check for delay
        updateDelayFlag(task);
        
        Task savedTask = taskRepository.save(task);
        return convertToResponse(savedTask);
    }
    
    public void deleteTask(Long taskId, Long deletedByEmployeeId) {
        Task task = getTaskById(taskId);
        Employee deletedBy = employeeRepository.findById(deletedByEmployeeId)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found"));
        
        // Role-based deletion logic
        if (deletedBy.getRole() != Role.ADMIN && 
            !deletedByEmployeeId.equals(task.getEmployeeAssignedTo().getId())) {
            throw new AccessDeniedException("Access denied");
        }
        
        task.setDeleted(true);
        taskRepository.save(task);
        
        activityLogService.logActivity(deletedBy, task, ActionType.DELETE,
                "Task deleted: " + task.getTitle());
    }
    
    public TaskResponse getTaskById(Long taskId, Long requestingEmployeeId) {
        Task task = getTaskById(taskId);
        
        // Check access permissions
        if (!canAccessTask(requestingEmployeeId, task.getEmployeeAssignedTo().getId())) {
            throw new AccessDeniedException("Access denied");
        }
        
        return convertToResponse(task);
    }
    
    public List<TaskResponse> getAllTasks(Long requestingEmployeeId) {
        Employee requestingEmployee = employeeRepository.findById(requestingEmployeeId)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found"));
        
        List<Task> tasks;
        
        if (requestingEmployee.getRole() == Role.ADMIN) {
            tasks = taskRepository.findAllActive();
        } else {
            tasks = taskRepository.findByEmployeeAssignedToIdAndDeletedFalse(requestingEmployeeId);
        }
        
        return tasks.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    public Page<TaskResponse> getAllTasksPaginated(Long requestingEmployeeId, Pageable pageable) {
        Employee requestingEmployee = employeeRepository.findById(requestingEmployeeId)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found"));
        
        Page<Task> tasks;
        
        if (requestingEmployee.getRole() == Role.ADMIN) {
            tasks = taskRepository.findAllActive(pageable);
        } else {
            tasks = taskRepository.findByEmployeeAssignedToIdAndDeletedFalse(requestingEmployeeId, pageable);
        }
        
        return tasks.map(this::convertToResponse);
    }
    
    public TaskResponse updateTaskStatus(Long taskId, Long statusId, Long updatedByEmployeeId) {
        Task task = getTaskById(taskId);
        Employee updatedBy = employeeRepository.findById(updatedByEmployeeId)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found"));
        
        // Check access permissions
        if (!canAccessTask(updatedByEmployeeId, task.getEmployeeAssignedTo().getId())) {
            throw new AccessDeniedException("Access denied");
        }
        
        Status newStatus = statusRepository.findById(statusId)
                .orElseThrow(() -> new EntityNotFoundException("Status not found"));
        Status oldStatus = task.getStatus();
        
        task.setStatus(newStatus);
        
        // Set end time if task is completed
        if (newStatus.getName().equalsIgnoreCase("Completed")) {
            task.setEndTime(LocalDateTime.now());
        }
        
        // Check for delay
        updateDelayFlag(task);
        
        Task savedTask = taskRepository.save(task);
        
        // Log status change
        activityLogService.logActivity(updatedBy, savedTask, ActionType.STATUS_CHANGE,
                "Status changed from " + oldStatus.getName() + " to " + newStatus.getName());
        
        return convertToResponse(savedTask);
    }
    
    private Task getTaskById(Long taskId) {
        return taskRepository.findById(taskId)
                .orElseThrow(() -> new EntityNotFoundException("Task not found with id: " + taskId));
    }
    
    private boolean canAccessTask(Long requestingEmployeeId, Long taskAssignedToId) {
        Employee requestingEmployee = employeeRepository.findById(requestingEmployeeId)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found"));
        
        // Admin can access all tasks
        if (requestingEmployee.getRole() == Role.ADMIN) {
            return true;
        }
        
        // Employee can only access their own tasks
        return requestingEmployeeId.equals(taskAssignedToId);
    }
    
    private Task convertToEntity(TaskRequest taskRequest) {
        Task task = new Task();
        
        task.setTitle(taskRequest.getTitle());
        task.setDescription(taskRequest.getDescription());
        task.setStartTime(taskRequest.getStartTime());
        task.setDueDate(taskRequest.getDueDate());
        task.setEndTime(taskRequest.getEndTime());
        task.setEstimatedHours(taskRequest.getEstimatedHours());
        task.setActualHours(taskRequest.getActualHours());
        task.setDelayReason(taskRequest.getDelayReason());
        task.setRemarks(taskRequest.getRemarks());
        
        // Set relationships
        Employee assignedTo = employeeRepository.findById(taskRequest.getEmployeeAssignedToId())
                .orElseThrow(() -> new EntityNotFoundException("Employee assigned to not found"));
        task.setEmployeeAssignedTo(assignedTo);
        
        Employee assignedBy = employeeRepository.findById(taskRequest.getAssignedById())
                .orElseThrow(() -> new EntityNotFoundException("Assigned by employee not found"));
        task.setAssignedBy(assignedBy);
        
        Project project = projectRepository.findById(taskRequest.getProjectId())
                .orElseThrow(() -> new EntityNotFoundException("Project not found"));
        task.setProject(project);
        
        com.employee.taskmanagement.entity.Module module = moduleRepository.findById(taskRequest.getModuleId())
                .orElseThrow(() -> new EntityNotFoundException("Module not found"));
        task.setModule(module);
        
        Priority priority = priorityRepository.findById(taskRequest.getPriorityId())
                .orElseThrow(() -> new EntityNotFoundException("Priority not found"));
        task.setPriority(priority);
        
        Status status = statusRepository.findById(taskRequest.getStatusId())
                .orElseThrow(() -> new EntityNotFoundException("Status not found"));
        task.setStatus(status);
        
        return task;
    }
    
    private void updateTaskFields(Task task, TaskRequest taskRequest) {
        task.setTitle(taskRequest.getTitle());
        task.setDescription(taskRequest.getDescription());
        task.setStartTime(taskRequest.getStartTime());
        task.setDueDate(taskRequest.getDueDate());
        task.setEndTime(taskRequest.getEndTime());
        task.setEstimatedHours(taskRequest.getEstimatedHours());
        task.setActualHours(taskRequest.getActualHours());
        task.setDelayReason(taskRequest.getDelayReason());
        task.setRemarks(taskRequest.getRemarks());
        
        // Update relationships if needed
        if (taskRequest.getEmployeeAssignedToId() != null) {
            Employee assignedTo = employeeRepository.findById(taskRequest.getEmployeeAssignedToId())
                    .orElseThrow(() -> new EntityNotFoundException("Employee assigned to not found"));
            task.setEmployeeAssignedTo(assignedTo);
        }
        
        if (taskRequest.getProjectId() != null) {
            Project project = projectRepository.findById(taskRequest.getProjectId())
                    .orElseThrow(() -> new EntityNotFoundException("Project not found"));
            task.setProject(project);
        }
        
        if (taskRequest.getModuleId() != null) {
            com.employee.taskmanagement.entity.Module module = moduleRepository.findById(taskRequest.getModuleId())
                    .orElseThrow(() -> new EntityNotFoundException("Module not found"));
            task.setModule(module);
        }
        
        if (taskRequest.getPriorityId() != null) {
            Priority priority = priorityRepository.findById(taskRequest.getPriorityId())
                    .orElseThrow(() -> new EntityNotFoundException("Priority not found"));
            task.setPriority(priority);
        }
        
        if (taskRequest.getStatusId() != null) {
            Status status = statusRepository.findById(taskRequest.getStatusId())
                    .orElseThrow(() -> new EntityNotFoundException("Status not found"));
            task.setStatus(status);
        }
    }
    
    private TaskResponse convertToResponse(Task task) {
        TaskResponse response = new TaskResponse();
        
        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setEmployeeAssignedToName(task.getEmployeeAssignedTo().getName());
        response.setEmployeeAssignedToEmail(task.getEmployeeAssignedTo().getEmail());
        response.setAssignedByName(task.getAssignedBy().getName());
        response.setAssignedByEmail(task.getAssignedBy().getEmail());
        response.setProjectName(task.getProject().getName());
        response.setModuleName(task.getModule().getModuleName());
        response.setPriorityName(task.getPriority().getName());
        response.setStatusName(task.getStatus().getName());
        response.setStartTime(task.getStartTime());
        response.setDueDate(task.getDueDate());
        response.setEndTime(task.getEndTime());
        response.setEstimatedHours(task.getEstimatedHours());
        response.setActualHours(task.getActualHours());
        response.setDelayReason(task.getDelayReason());
        response.setRemarks(task.getRemarks());
        response.setDelayFlag(task.getDelayFlag());
        response.setCreatedAt(task.getCreatedAt());
        
        return response;
    }
    
    private void updateDelayFlag(Task task) {
        boolean isDelayed = false;
        
        if (task.getDueDate() != null && 
            task.getStatus() != null && 
            !task.getStatus().getName().equalsIgnoreCase("Completed") &&
            task.getDueDate().isBefore(LocalDateTime.now())) {
            isDelayed = true;
        }
        
        task.setDelayFlag(isDelayed);
    }
}
