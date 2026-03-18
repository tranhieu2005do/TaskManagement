package com.java_spring_boot.first_demo.repository;

import com.java_spring_boot.first_demo.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeamRepository extends JpaRepository<Team,Long> {
}
