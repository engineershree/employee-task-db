package com.employee.taskmanagement.repository;

import com.employee.taskmanagement.entity.Employee;
import com.employee.taskmanagement.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    
    Optional<Employee> findByEmail(String email);
    
    boolean existsByEmail(String email);
    
    List<Employee> findByRole(Role role);
    
    @Query("SELECT e FROM Employee e WHERE e.deleted = false")
    List<Employee> findAllActive();
    
    @Query("SELECT COUNT(e) FROM Employee e WHERE e.role = :role AND e.deleted = false")
    long countByRole(@Param("role") Role role);
}
