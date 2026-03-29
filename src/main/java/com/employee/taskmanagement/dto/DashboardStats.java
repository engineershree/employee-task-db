package com.employee.taskmanagement.dto;

import java.util.List;

public class DashboardStats {
    
    private long totalTasks;
    private long completedTasks;
    private long pendingTasks;
    private long delayedTasks;
    private List<EmployeeStats> employeeStats;
    
    // Constructors
    public DashboardStats() {}
    
    public DashboardStats(long totalTasks, long completedTasks, long pendingTasks, long delayedTasks, List<EmployeeStats> employeeStats) {
        this.totalTasks = totalTasks;
        this.completedTasks = completedTasks;
        this.pendingTasks = pendingTasks;
        this.delayedTasks = delayedTasks;
        this.employeeStats = employeeStats;
    }
    
    // Getters and Setters
    public long getTotalTasks() {
        return totalTasks;
    }
    
    public void setTotalTasks(long totalTasks) {
        this.totalTasks = totalTasks;
    }
    
    public long getCompletedTasks() {
        return completedTasks;
    }
    
    public void setCompletedTasks(long completedTasks) {
        this.completedTasks = completedTasks;
    }
    
    public long getPendingTasks() {
        return pendingTasks;
    }
    
    public void setPendingTasks(long pendingTasks) {
        this.pendingTasks = pendingTasks;
    }
    
    public long getDelayedTasks() {
        return delayedTasks;
    }
    
    public void setDelayedTasks(long delayedTasks) {
        this.delayedTasks = delayedTasks;
    }
    
    public List<EmployeeStats> getEmployeeStats() {
        return employeeStats;
    }
    
    public void setEmployeeStats(List<EmployeeStats> employeeStats) {
        this.employeeStats = employeeStats;
    }
    
    // Inner class for employee stats
    public static class EmployeeStats {
        private Long employeeId;
        private String employeeName;
        private String employeeEmail;
        private long totalTasks;
        private long completedTasks;
        private long pendingTasks;
        private long delayedTasks;
        
        // Constructors
        public EmployeeStats() {}
        
        public EmployeeStats(Long employeeId, String employeeName, String employeeEmail, 
                           long totalTasks, long completedTasks, long pendingTasks, long delayedTasks) {
            this.employeeId = employeeId;
            this.employeeName = employeeName;
            this.employeeEmail = employeeEmail;
            this.totalTasks = totalTasks;
            this.completedTasks = completedTasks;
            this.pendingTasks = pendingTasks;
            this.delayedTasks = delayedTasks;
        }
        
        // Getters and Setters
        public Long getEmployeeId() {
            return employeeId;
        }
        
        public void setEmployeeId(Long employeeId) {
            this.employeeId = employeeId;
        }
        
        public String getEmployeeName() {
            return employeeName;
        }
        
        public void setEmployeeName(String employeeName) {
            this.employeeName = employeeName;
        }
        
        public String getEmployeeEmail() {
            return employeeEmail;
        }
        
        public void setEmployeeEmail(String employeeEmail) {
            this.employeeEmail = employeeEmail;
        }
        
        public long getTotalTasks() {
            return totalTasks;
        }
        
        public void setTotalTasks(long totalTasks) {
            this.totalTasks = totalTasks;
        }
        
        public long getCompletedTasks() {
            return completedTasks;
        }
        
        public void setCompletedTasks(long completedTasks) {
            this.completedTasks = completedTasks;
        }
        
        public long getPendingTasks() {
            return pendingTasks;
        }
        
        public void setPendingTasks(long pendingTasks) {
            this.pendingTasks = pendingTasks;
        }
        
        public long getDelayedTasks() {
            return delayedTasks;
        }
        
        public void setDelayedTasks(long delayedTasks) {
            this.delayedTasks = delayedTasks;
        }
    }
}
