package com.code.youtube.hostalManagement.repository;

import com.code.youtube.hostalManagement.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}