package com.employee.taskmanagement.repository;

import com.employee.taskmanagement.entity.Module;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ModuleRepository extends JpaRepository<Module, Long> {
    
    Optional<Module> findByModuleNameAndProjectId(String moduleName, Long projectId);
    
    List<Module> findByProjectId(Long projectId);
    
    @Query("SELECT m FROM Module m WHERE m.project.deleted = false")
    List<Module> findAllActive();
    
    @Query("SELECT COUNT(m) FROM Module m WHERE m.project.id = :projectId AND m.project.deleted = false")
    long countByProjectId(@Param("projectId") Long projectId);
}
