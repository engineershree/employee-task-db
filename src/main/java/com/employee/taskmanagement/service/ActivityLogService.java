package com.employee.taskmanagement.service;

import com.employee.taskmanagement.entity.ActivityLog;
import com.employee.taskmanagement.entity.ActionType;
import com.employee.taskmanagement.entity.Employee;
import com.employee.taskmanagement.entity.Task;
import com.employee.taskmanagement.repository.ActivityLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ActivityLogService {
    
    @Autowired
    private ActivityLogRepository activityLogRepository;
    
    public ActivityLog logActivity(Employee employee, Task task, ActionType actionType, String description) {
        ActivityLog activityLog = new ActivityLog(employee, task, actionType, description);
        return activityLogRepository.save(activityLog);
    }
    
    public List<ActivityLog> getEmployeeActivityLogs(Long employeeId) {
        return activityLogRepository.findByEmployeeIdOrderByTimestampDesc(employeeId);
    }
    
    public List<ActivityLog> getTaskActivityLogs(Long taskId) {
        return activityLogRepository.findByTaskIdOrderByTimestampDesc(taskId);
    }
    
    public List<ActivityLog> getEmployeeActivityLogsByDateRange(Long employeeId, LocalDateTime startDate, LocalDateTime endDate) {
        return activityLogRepository.findByEmployeeIdAndDateRange(employeeId, startDate, endDate);
    }
    
    public List<ActivityLog> getTaskActivityLogsByDateRange(Long taskId, LocalDateTime startDate, LocalDateTime endDate) {
        return activityLogRepository.findByTaskIdAndDateRange(taskId, startDate, endDate);
    }
    
    public long getEmployeeActivityCount(Long employeeId, LocalDateTime startDate, LocalDateTime endDate) {
        return activityLogRepository.countByEmployeeIdAndDateRange(employeeId, startDate, endDate);
    }
}
