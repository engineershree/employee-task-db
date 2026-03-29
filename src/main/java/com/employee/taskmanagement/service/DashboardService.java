package com.employee.taskmanagement.service;

import com.employee.taskmanagement.dto.DashboardStats;
import com.employee.taskmanagement.entity.Employee;
import com.employee.taskmanagement.entity.Role;
import com.employee.taskmanagement.repository.EmployeeRepository;
import com.employee.taskmanagement.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DashboardService {
    
    @Autowired
    private TaskRepository taskRepository;
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    public DashboardStats getDashboardStats() {
        long totalTasks = taskRepository.countActive();
        long completedTasks = taskRepository.countByStatusName("Completed");
        long pendingTasks = taskRepository.countByStatusName("Pending");
        long delayedTasks = taskRepository.countDelayed();
        
        List<DashboardStats.EmployeeStats> employeeStats = getEmployeeStats();
        
        return new DashboardStats(totalTasks, completedTasks, pendingTasks, delayedTasks, employeeStats);
    }
    
    private List<DashboardStats.EmployeeStats> getEmployeeStats() {
        List<DashboardStats.EmployeeStats> stats = new ArrayList<>();
        List<Employee> employees = employeeRepository.findAllActive();
        
        for (Employee employee : employees) {
            long totalTasks = taskRepository.countByEmployeeAssignedToId(employee.getId());
            long completedTasks = taskRepository.countByEmployeeAssignedToIdAndStatusName(employee.getId(), "Completed");
            long pendingTasks = taskRepository.countByEmployeeAssignedToIdAndStatusName(employee.getId(), "Pending");
            long delayedTasks = taskRepository.countDelayedTasksByEmployee(employee.getId());
            
            DashboardStats.EmployeeStats employeeStat = new DashboardStats.EmployeeStats(
                    employee.getId(),
                    employee.getName(),
                    employee.getEmail(),
                    totalTasks,
                    completedTasks,
                    pendingTasks,
                    delayedTasks
            );
            
            stats.add(employeeStat);
        }
        
        return stats;
    }
    
    public DashboardStats getEmployeeDashboardStats(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        
        long totalTasks = taskRepository.countByEmployeeAssignedToId(employee.getId());
        long completedTasks = taskRepository.countByEmployeeAssignedToIdAndStatusName(employee.getId(), "Completed");
        long pendingTasks = taskRepository.countByEmployeeAssignedToIdAndStatusName(employee.getId(), "Pending");
        long delayedTasks = taskRepository.countDelayedTasksByEmployee(employee.getId());
        
        List<DashboardStats.EmployeeStats> employeeStats = new ArrayList<>();
        DashboardStats.EmployeeStats stat = new DashboardStats.EmployeeStats(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                totalTasks,
                completedTasks,
                pendingTasks,
                delayedTasks
        );
        employeeStats.add(stat);
        
        return new DashboardStats(totalTasks, completedTasks, pendingTasks, delayedTasks, employeeStats);
    }
}
