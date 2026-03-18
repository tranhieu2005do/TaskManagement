package com.java_spring_boot.first_demo.repository;

import com.java_spring_boot.first_demo.entity.TeamMember;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeamMemberRepository extends JpaRepository<TeamMember,Long> {
}
