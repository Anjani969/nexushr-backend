package com.nexushr.nexushrbackend.repository;

import com.nexushr.nexushrbackend.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EmployeeRepository extends JpaRepository<Employee, UUID> {
}