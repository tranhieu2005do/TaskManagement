package com.java_spring_boot.first_demo.repository;

import com.java_spring_boot.first_demo.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task,Long> {
}
