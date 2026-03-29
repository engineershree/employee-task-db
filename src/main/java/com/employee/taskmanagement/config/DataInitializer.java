package com.employee.taskmanagement.config;

import com.employee.taskmanagement.entity.*;
import com.employee.taskmanagement.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    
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
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        initializePriorities();
        initializeStatuses();
        initializeEmployees();
        initializeProjects();
        initializeModules();
    }
    
    private void initializePriorities() {
        if (priorityRepository.count() == 0) {
            priorityRepository.save(new Priority("High"));
            priorityRepository.save(new Priority("Medium"));
            priorityRepository.save(new Priority("Low"));
            System.out.println("Priorities initialized");
        }
    }
    
    private void initializeStatuses() {
        if (statusRepository.count() == 0) {
            statusRepository.save(new Status("Pending"));
            statusRepository.save(new Status("In Progress"));
            statusRepository.save(new Status("Completed"));
            statusRepository.save(new Status("Blocked"));
            statusRepository.save(new Status("Delayed"));
            System.out.println("Statuses initialized");
        }
    }
    
    private void initializeEmployees() {
        if (employeeRepository.count() == 0) {
            Employee admin = new Employee();
            admin.setName("Admin User");
            admin.setEmail("admin@company.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(Role.ADMIN);
            admin.setDeleted(false);
            employeeRepository.save(admin);
            
            Employee employee1 = new Employee();
            employee1.setName("John Doe");
            employee1.setEmail("john@company.com");
            employee1.setPassword(passwordEncoder.encode("john123"));
            employee1.setRole(Role.EMPLOYEE);
            employee1.setDeleted(false);
            employeeRepository.save(employee1);
            
            Employee employee2 = new Employee();
            employee2.setName("Jane Smith");
            employee2.setEmail("jane@company.com");
            employee2.setPassword(passwordEncoder.encode("jane123"));
            employee2.setRole(Role.EMPLOYEE);
            employee2.setDeleted(false);
            employeeRepository.save(employee2);
            
            System.out.println("Employees initialized");
        }
    }
    
    private void initializeProjects() {
        if (projectRepository.count() == 0) {
            Project project1 = new Project();
            project1.setName("Employee Management System");
            project1.setDescription("System for managing employee tasks and activities");
            project1.setDeleted(false);
            projectRepository.save(project1);
            
            Project project2 = new Project();
            project2.setName("Customer Portal");
            project2.setDescription("Web portal for customer management");
            project2.setDeleted(false);
            projectRepository.save(project2);
            
            System.out.println("Projects initialized");
        }
    }
    
    private void initializeModules() {
        if (moduleRepository.count() == 0) {
            Project project1 = projectRepository.findByName("Employee Management System").orElse(null);
            Project project2 = projectRepository.findByName("Customer Portal").orElse(null);
            
            if (project1 != null) {
                com.employee.taskmanagement.entity.Module module1 = new com.employee.taskmanagement.entity.Module();
                module1.setModuleName("Authentication");
                module1.setProject(project1);
                moduleRepository.save(module1);
                
                com.employee.taskmanagement.entity.Module module2 = new com.employee.taskmanagement.entity.Module();
                module2.setModuleName("Task Management");
                module2.setProject(project1);
                moduleRepository.save(module2);
            }
            
            if (project2 != null) {
                com.employee.taskmanagement.entity.Module module3 = new com.employee.taskmanagement.entity.Module();
                module3.setModuleName("User Registration");
                module3.setProject(project2);
                moduleRepository.save(module3);
                
                com.employee.taskmanagement.entity.Module module4 = new com.employee.taskmanagement.entity.Module();
                module4.setModuleName("Profile Management");
                module4.setProject(project2);
                moduleRepository.save(module4);
            }
            
            System.out.println("Modules initialized");
        }
    }
}
