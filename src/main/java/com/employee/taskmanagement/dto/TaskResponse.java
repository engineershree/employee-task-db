package com.employee.taskmanagement.dto;

import java.time.LocalDateTime;

public class TaskResponse {
    
    private Long id;
    private String title;
    private String description;
    private String employeeAssignedToName;
    private String employeeAssignedToEmail;
    private String assignedByName;
    private String assignedByEmail;
    private String projectName;
    private String moduleName;
    private String priorityName;
    private String statusName;
    private LocalDateTime startTime;
    private LocalDateTime dueDate;
    private LocalDateTime endTime;
    private Double estimatedHours;
    private Double actualHours;
    private String delayReason;
    private String remarks;
    private Boolean delayFlag;
    private LocalDateTime createdAt;
    
    // Constructors
    public TaskResponse() {}
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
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
    
    public String getEmployeeAssignedToName() {
        return employeeAssignedToName;
    }
    
    public void setEmployeeAssignedToName(String employeeAssignedToName) {
        this.employeeAssignedToName = employeeAssignedToName;
    }
    
    public String getEmployeeAssignedToEmail() {
        return employeeAssignedToEmail;
    }
    
    public void setEmployeeAssignedToEmail(String employeeAssignedToEmail) {
        this.employeeAssignedToEmail = employeeAssignedToEmail;
    }
    
    public String getAssignedByName() {
        return assignedByName;
    }
    
    public void setAssignedByName(String assignedByName) {
        this.assignedByName = assignedByName;
    }
    
    public String getAssignedByEmail() {
        return assignedByEmail;
    }
    
    public void setAssignedByEmail(String assignedByEmail) {
        this.assignedByEmail = assignedByEmail;
    }
    
    public String getProjectName() {
        return projectName;
    }
    
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }
    
    public String getModuleName() {
        return moduleName;
    }
    
    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }
    
    public String getPriorityName() {
        return priorityName;
    }
    
    public void setPriorityName(String priorityName) {
        this.priorityName = priorityName;
    }
    
    public String getStatusName() {
        return statusName;
    }
    
    public void setStatusName(String statusName) {
        this.statusName = statusName;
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
    
    public Boolean getDelayFlag() {
        return delayFlag;
    }
    
    public void setDelayFlag(Boolean delayFlag) {
        this.delayFlag = delayFlag;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
