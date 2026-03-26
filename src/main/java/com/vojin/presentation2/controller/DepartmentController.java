package com.vojin.presentation2.controller;

import com.vojin.presentation2.dto.DepartmentDTO;
import com.vojin.presentation2.service.DepartmentService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
@AllArgsConstructor
public class DepartmentController {

    private DepartmentService departmentService;

    @GetMapping
    public ResponseEntity<List<DepartmentDTO>> getAllDepartments (){
        List<DepartmentDTO> response = departmentService.getAllDepartments();
        return ResponseEntity.ok(response);
    }

    @GetMapping("{id}")
    public ResponseEntity<DepartmentDTO> getDepartment(@PathVariable("id") Long department_id){
        DepartmentDTO response = departmentService.getDepartment(department_id);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<DepartmentDTO> createDepartment(@RequestBody DepartmentDTO departmentDTO){
        DepartmentDTO response = departmentService.createDepartment(departmentDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("{id}")
    public ResponseEntity<String> updateDepartment(@PathVariable("id") Long department_id, @RequestBody DepartmentDTO departmentDTO){
        String response = departmentService.updateDepartment(department_id,departmentDTO);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteDepartment(@PathVariable("id") Long department_id){
        String response = departmentService.deleteDepartment(department_id);
        return ResponseEntity.ok(response);
    }

}

