package com.employee.taskmanagement.controller;

import com.employee.taskmanagement.dto.DashboardStats;
import com.employee.taskmanagement.security.JwtUtil;
import com.employee.taskmanagement.service.DashboardService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {
    
    @Autowired
    private DashboardService dashboardService;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @GetMapping("/stats")
    public ResponseEntity<DashboardStats> getDashboardStats(HttpServletRequest request) {
        Long employeeId = extractEmployeeId(request);
        String role = extractRole(request);
        
        DashboardStats stats;
        if ("ADMIN".equals(role)) {
            stats = dashboardService.getDashboardStats();
        } else {
            stats = dashboardService.getEmployeeDashboardStats(employeeId);
        }
        
        return ResponseEntity.ok(stats);
    }
    
    private Long extractEmployeeId(HttpServletRequest request) {
        String token = extractTokenFromRequest(request);
        return jwtUtil.extractUserId(token);
    }
    
    private String extractRole(HttpServletRequest request) {
        String token = extractTokenFromRequest(request);
        return jwtUtil.extractRole(token);
    }
    
    private String extractTokenFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        throw new RuntimeException("JWT token is missing");
    }
}
