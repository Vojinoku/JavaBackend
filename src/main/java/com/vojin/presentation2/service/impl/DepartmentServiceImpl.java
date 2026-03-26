package com.vojin.presentation2.service.impl;

import com.vojin.presentation2.dto.DepartmentDTO;
import com.vojin.presentation2.entity.Department;
import com.vojin.presentation2.exception.ResourceNotFoundException;
import com.vojin.presentation2.repository.DepartmentRepository;
import com.vojin.presentation2.service.DepartmentService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private DepartmentRepository departmentRepository;
    private ModelMapper modelMapper;

    @Override
    public List<DepartmentDTO> getAllDepartments() {
        return departmentRepository.findAll().stream().map(department -> modelMapper.map(department, DepartmentDTO.class)).collect(Collectors.toList());
    }

    @Override
    public DepartmentDTO getDepartment(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("departmen with id: "+id+"doesn't exist."));
        return modelMapper.map(department,DepartmentDTO.class);
    }

    @Override
    public DepartmentDTO createDepartment(DepartmentDTO departmentDTO) {
        Department department = new Department();
        department.setName(departmentDTO.getName());
        department.setDescription(departmentDTO.getDescription());
        Department savedDepartment = departmentRepository.save(department);
        return modelMapper.map(savedDepartment,DepartmentDTO.class);
    }

    @Override
    public String updateDepartment(Long id, DepartmentDTO departmentDTO) {
        Department departmentToUpdate = departmentRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("department with id: "+id+"doesn't exist."));
        departmentToUpdate.setDescription(departmentDTO.getDescription());
        departmentToUpdate.setName(departmentDTO.getName());
        departmentRepository.save(departmentToUpdate);
        return "Department updated successfully";
    }

    @Override
    public String deleteDepartment(Long id) {
        Department departmentToDelete = departmentRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("departmen with id: "+id+"doesn't exist."));
        departmentRepository.delete(departmentToDelete);
        return "Department deleted successfully!";
    }
}
