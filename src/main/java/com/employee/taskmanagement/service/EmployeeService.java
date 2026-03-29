package com.employee.taskmanagement.service;

import com.employee.taskmanagement.dto.LoginRequest;
import com.employee.taskmanagement.dto.LoginResponse;
import com.employee.taskmanagement.entity.Employee;
import com.employee.taskmanagement.entity.Role;
import com.employee.taskmanagement.exception.AccessDeniedException;
import com.employee.taskmanagement.exception.EntityNotFoundException;
import com.employee.taskmanagement.repository.EmployeeRepository;
import com.employee.taskmanagement.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    public LoginResponse login(LoginRequest loginRequest) {
        Optional<Employee> employeeOpt = employeeRepository.findByEmail(loginRequest.getEmail());
        
        if (employeeOpt.isEmpty()) {
            throw new EntityNotFoundException("Employee not found with email: " + loginRequest.getEmail());
        }
        
        Employee employee = employeeOpt.get();
        
        if (!passwordEncoder.matches(loginRequest.getPassword(), employee.getPassword())) {
            throw new AccessDeniedException("Invalid password");
        }
        
        if (employee.getDeleted()) {
            throw new AccessDeniedException("Employee account is deactivated");
        }
        
        String token = jwtUtil.generateToken(employee.getEmail(), employee.getRole().name(), employee.getId());
        
        return new LoginResponse(
                token,
                employee.getEmail(),
                employee.getName(),
                employee.getRole(),
                employee.getId()
        );
    }
    
    public Employee createEmployee(Employee employee) {
        if (employeeRepository.existsByEmail(employee.getEmail())) {
            throw new AccessDeniedException("Email already exists: " + employee.getEmail());
        }
        
        employee.setPassword(passwordEncoder.encode(employee.getPassword()));
        employee.setDeleted(false);
        
        return employeeRepository.save(employee);
    }
    
    public Employee updateEmployee(Long id, Employee employeeDetails) {
        Employee employee = getEmployeeById(id);
        
        if (!employee.getEmail().equals(employeeDetails.getEmail()) && 
            employeeRepository.existsByEmail(employeeDetails.getEmail())) {
            throw new AccessDeniedException("Email already exists: " + employeeDetails.getEmail());
        }
        
        employee.setName(employeeDetails.getName());
        employee.setEmail(employeeDetails.getEmail());
        employee.setRole(employeeDetails.getRole());
        
        if (employeeDetails.getPassword() != null && !employeeDetails.getPassword().isEmpty()) {
            employee.setPassword(passwordEncoder.encode(employeeDetails.getPassword()));
        }
        
        return employeeRepository.save(employee);
    }
    
    public void deleteEmployee(Long id) {
        Employee employee = getEmployeeById(id);
        employee.setDeleted(true);
        employeeRepository.save(employee);
    }
    
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found with id: " + id));
    }
    
    public Employee getEmployeeByEmail(String email) {
        return employeeRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found with email: " + email));
    }
    
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAllActive();
    }
    
    public List<Employee> getEmployeesByRole(Role role) {
        return employeeRepository.findByRole(role);
    }
    
    public boolean isEmployeeAdmin(Long employeeId) {
        Employee employee = getEmployeeById(employeeId);
        return employee.getRole() == Role.ADMIN;
    }
    
    public boolean canAccessTask(Long employeeId, Long taskAssignedToId) {
        Employee employee = getEmployeeById(employeeId);
        
        // Admin can access all tasks
        if (employee.getRole() == Role.ADMIN) {
            return true;
        }
        
        // Employee can only access their own tasks
        return employeeId.equals(taskAssignedToId);
    }
}
