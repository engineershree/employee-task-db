package com.employee.taskmanagement.repository;

import com.employee.taskmanagement.entity.Task;
import com.employee.taskmanagement.entity.Employee;
import com.employee.taskmanagement.entity.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    
    List<Task> findByEmployeeAssignedToId(Long employeeId);
    
    List<Task> findByAssignedById(Long assignedById);
    
    List<Task> findByProjectId(Long projectId);
    
    List<Task> findByModuleId(Long moduleId);
    
    List<Task> findByPriorityId(Long priorityId);
    
    List<Task> findByStatusId(Long statusId);
    
    @Query("SELECT t FROM Task t WHERE t.deleted = false")
    List<Task> findAllActive();
    
    @Query("SELECT t FROM Task t WHERE t.employeeAssignedTo.id = :employeeId AND t.deleted = false")
    List<Task> findByEmployeeAssignedToIdAndDeletedFalse(@Param("employeeId") Long employeeId);
    
    @Query("SELECT t FROM Task t WHERE t.status.name = :statusName AND t.deleted = false")
    List<Task> findByStatusName(@Param("statusName") String statusName);
    
    @Query("SELECT t FROM Task t WHERE t.dueDate < :currentDate AND t.status.name != 'Completed' AND t.deleted = false")
    List<Task> findOverdueTasks(@Param("currentDate") LocalDateTime currentDate);
    
    @Query("SELECT COUNT(t) FROM Task t WHERE t.employeeAssignedTo.id = :employeeId AND t.deleted = false")
    long countByEmployeeAssignedToId(@Param("employeeId") Long employeeId);
    
    @Query("SELECT COUNT(t) FROM Task t WHERE t.status.name = :statusName AND t.deleted = false")
    long countByStatusName(@Param("statusName") String statusName);
    
    @Query("SELECT COUNT(t) FROM Task t WHERE t.deleted = false")
    long countActive();
    
    @Query("SELECT COUNT(t) FROM Task t WHERE t.delayFlag = true AND t.deleted = false")
    long countDelayed();
    
    @Query("SELECT COUNT(t) FROM Task t WHERE t.employeeAssignedTo.id = :employeeId AND t.delayFlag = true AND t.deleted = false")
    long countDelayedTasksByEmployee(@Param("employeeId") Long employeeId);
    
    @Query("SELECT COUNT(t) FROM Task t WHERE t.employeeAssignedTo.id = :employeeId AND t.status.name = :statusName AND t.deleted = false")
    long countByEmployeeAssignedToIdAndStatusName(@Param("employeeId") Long employeeId, @Param("statusName") String statusName);
    
    // Pagination methods with JOIN FETCH to avoid N+1 queries
    @Query("SELECT t FROM Task t JOIN FETCH t.employeeAssignedTo JOIN FETCH t.project JOIN FETCH t.module JOIN FETCH t.priority JOIN FETCH t.status WHERE t.deleted = false ORDER BY t.createdAt DESC")
    Page<Task> findAllActive(Pageable pageable);
    
    @Query("SELECT t FROM Task t JOIN FETCH t.employeeAssignedTo JOIN FETCH t.project JOIN FETCH t.module JOIN FETCH t.priority JOIN FETCH t.status WHERE t.employeeAssignedTo.id = :employeeId AND t.deleted = false ORDER BY t.createdAt DESC")
    Page<Task> findByEmployeeAssignedToIdAndDeletedFalse(@Param("employeeId") Long employeeId, Pageable pageable);
}
