package com.vojin.presentation2.controller;

import com.vojin.presentation2.dto.UpdateDTO;
import com.vojin.presentation2.dto.UserDTO;
import com.vojin.presentation2.service.UsersService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("api/employees")
@AllArgsConstructor
public class UsersController {

    private UsersService usersService;

    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllEmployees(){
        List<UserDTO> response = usersService.getAllEmployees();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getEmployee(@PathVariable("id") Long employeeId){
        UserDTO response = usersService.getEmployee(employeeId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> updateEmployee(@PathVariable("id") Long employeeId, @RequestBody UpdateDTO updateDTO){
        UserDTO response = usersService.updateEmployee(employeeId, updateDTO);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable("id") Long employeeId){
        String response = usersService.deleteEmployee(employeeId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}
