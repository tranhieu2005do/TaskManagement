package com.java_spring_boot.first_demo.repository;

import com.java_spring_boot.first_demo.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification,Long> {
}
