package com.java_spring_boot.first_demo.repository;

import com.java_spring_boot.first_demo.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment,Long> {
}
