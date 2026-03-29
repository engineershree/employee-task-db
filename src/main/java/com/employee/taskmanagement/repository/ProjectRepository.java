package com.employee.taskmanagement.repository;

import com.employee.taskmanagement.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    
    Optional<Project> findByName(String name);
    
    boolean existsByName(String name);
    
    @Query("SELECT p FROM Project p WHERE p.deleted = false")
    List<Project> findAllActive();
    
    @Query("SELECT COUNT(p) FROM Project p WHERE p.deleted = false")
    long countActive();
}
