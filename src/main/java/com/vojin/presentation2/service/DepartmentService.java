package com.vojin.presentation2.service;

import com.vojin.presentation2.dto.DepartmentDTO;

import java.util.List;

public interface DepartmentService {
    List<DepartmentDTO> getAllDepartments();
    DepartmentDTO getDepartment(Long id);
    DepartmentDTO createDepartment(DepartmentDTO departmentDTO);
    String updateDepartment(Long id, DepartmentDTO departmentDTO);
    String deleteDepartment(Long id);
}
