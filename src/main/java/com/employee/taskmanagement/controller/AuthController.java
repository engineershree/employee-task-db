package com.employee.taskmanagement.controller;

import com.employee.taskmanagement.dto.LoginRequest;
import com.employee.taskmanagement.dto.LoginResponse;
import com.employee.taskmanagement.dto.EmployeeDTO;
import com.employee.taskmanagement.entity.Employee;
import com.employee.taskmanagement.entity.Role;
import com.employee.taskmanagement.security.JwtUtil;
import com.employee.taskmanagement.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    
    @Autowired
    private EmployeeService employeeService;
    
    @Autowired
    private AuthenticationManager authenticationManager;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        try {
            // Authenticate the user
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword())
            );
            
            SecurityContextHolder.getContext().setAuthentication(authentication);
            
            // Get user details
            Employee employee = employeeService.getEmployeeByEmail(loginRequest.getEmail());
            
            // Generate JWT token
            String token = jwtUtil.generateToken(employee.getEmail(), employee.getRole().toString(), employee.getId());
            
            // Create response with JWT token
            LoginResponse response = new LoginResponse();
            response.setEmail(employee.getEmail());
            response.setName(employee.getName());
            response.setRole(employee.getRole());
            response.setEmployeeId(employee.getId());
            response.setToken(token);
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PostMapping("/register")
    public ResponseEntity<EmployeeDTO> register(@Valid @RequestBody EmployeeDTO employeeDTO) {
        try {
            // Convert DTO to Entity
            Employee employee = new Employee();
            employee.setName(employeeDTO.getName());
            employee.setEmail(employeeDTO.getEmail());
            employee.setPassword(employeeDTO.getPassword());
            
            // Set default role if not provided
            if (employeeDTO.getRole() == null) {
                employee.setRole(Role.EMPLOYEE);
            } else {
                employee.setRole(employeeDTO.getRole());
            }
            
            // Create employee
            Employee createdEmployee = employeeService.createEmployee(employee);
            
            // Convert back to DTO for response
            EmployeeDTO responseDTO = new EmployeeDTO();
            responseDTO.setId(createdEmployee.getId());
            responseDTO.setName(createdEmployee.getName());
            responseDTO.setEmail(createdEmployee.getEmail());
            responseDTO.setRole(createdEmployee.getRole());
            // Don't send password back
            
            return ResponseEntity.ok(responseDTO);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
