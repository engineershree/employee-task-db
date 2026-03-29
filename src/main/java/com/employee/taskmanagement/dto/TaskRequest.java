package com.employee.taskmanagement.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public class TaskRequest {
    
    @NotBlank(message = "Task title is required")
    @Size(max = 200, message = "Task title must not exceed 200 characters")
    private String title;
    
    private String description;
    
    @NotNull(message = "Employee assigned to is required")
    private Long employeeAssignedToId;
    
    @NotNull(message = "Assigned by is required")
    private Long assignedById;
    
    @NotNull(message = "Project is required")
    private Long projectId;
    
    @NotNull(message = "Module is required")
    private Long moduleId;
    
    @NotNull(message = "Priority is required")
    private Long priorityId;
    
    @NotNull(message = "Status is required")
    private Long statusId;
    
    private LocalDateTime startTime;
    private LocalDateTime dueDate;
    private LocalDateTime endTime;
    private Double estimatedHours;
    private Double actualHours;
    private String delayReason;
    private String remarks;
    
    // Constructors
    public TaskRequest() {}
    
    // Getters and Setters
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Long getEmployeeAssignedToId() {
        return employeeAssignedToId;
    }
    
    public void setEmployeeAssignedToId(Long employeeAssignedToId) {
        this.employeeAssignedToId = employeeAssignedToId;
    }
    
    public Long getAssignedById() {
        return assignedById;
    }
    
    public void setAssignedById(Long assignedById) {
        this.assignedById = assignedById;
    }
    
    public Long getProjectId() {
        return projectId;
    }
    
    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }
    
    public Long getModuleId() {
        return moduleId;
    }
    
    public void setModuleId(Long moduleId) {
        this.moduleId = moduleId;
    }
    
    public Long getPriorityId() {
        return priorityId;
    }
    
    public void setPriorityId(Long priorityId) {
        this.priorityId = priorityId;
    }
    
    public Long getStatusId() {
        return statusId;
    }
    
    public void setStatusId(Long statusId) {
        this.statusId = statusId;
    }
    
    public LocalDateTime getStartTime() {
        return startTime;
    }
    
    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }
    
    public LocalDateTime getDueDate() {
        return dueDate;
    }
    
    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }
    
    public LocalDateTime getEndTime() {
        return endTime;
    }
    
    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }
    
    public Double getEstimatedHours() {
        return estimatedHours;
    }
    
    public void setEstimatedHours(Double estimatedHours) {
        this.estimatedHours = estimatedHours;
    }
    
    public Double getActualHours() {
        return actualHours;
    }
    
    public void setActualHours(Double actualHours) {
        this.actualHours = actualHours;
    }
    
    public String getDelayReason() {
        return delayReason;
    }
    
    public void setDelayReason(String delayReason) {
        this.delayReason = delayReason;
    }
    
    public String getRemarks() {
        return remarks;
    }
    
    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
