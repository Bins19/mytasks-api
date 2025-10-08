package com.projects.mytasks_api.repository;

import com.projects.mytasks_api.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
