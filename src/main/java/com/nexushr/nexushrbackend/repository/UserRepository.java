package com.nexushr.nexushrbackend.repository;

import com.nexushr.nexushrbackend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
}
