package com.java_spring_boot.first_demo.repository;

import com.java_spring_boot.first_demo.entity.TaskAssignment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskAssignmentRepository extends JpaRepository<TaskAssignment,Long> {
}
