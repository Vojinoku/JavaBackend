package com.vojin.presentation2.repository;

import com.vojin.presentation2.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
