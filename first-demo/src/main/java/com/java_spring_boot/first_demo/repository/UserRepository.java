package com.java_spring_boot.first_demo.repository;

import com.java_spring_boot.first_demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
