package com.employee.taskmanagement.repository;

import com.employee.taskmanagement.entity.ActivityLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ActivityLogRepository extends JpaRepository<ActivityLog, Long> {
    
    List<ActivityLog> findByEmployeeId(Long employeeId);
    
    List<ActivityLog> findByTaskId(Long taskId);
    
    List<ActivityLog> findByEmployeeIdOrderByTimestampDesc(Long employeeId);
    
    List<ActivityLog> findByTaskIdOrderByTimestampDesc(Long taskId);
    
    @Query("SELECT a FROM ActivityLog a WHERE a.employee.id = :employeeId AND a.timestamp >= :startDate AND a.timestamp <= :endDate ORDER BY a.timestamp DESC")
    List<ActivityLog> findByEmployeeIdAndDateRange(@Param("employeeId") Long employeeId, 
                                                   @Param("startDate") LocalDateTime startDate, 
                                                   @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT a FROM ActivityLog a WHERE a.task.id = :taskId AND a.timestamp >= :startDate AND a.timestamp <= :endDate ORDER BY a.timestamp DESC")
    List<ActivityLog> findByTaskIdAndDateRange(@Param("taskId") Long taskId, 
                                               @Param("startDate") LocalDateTime startDate, 
                                               @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT COUNT(a) FROM ActivityLog a WHERE a.employee.id = :employeeId AND a.timestamp >= :startDate AND a.timestamp <= :endDate")
    long countByEmployeeIdAndDateRange(@Param("employeeId") Long employeeId, 
                                       @Param("startDate") LocalDateTime startDate, 
                                       @Param("endDate") LocalDateTime endDate);
}
