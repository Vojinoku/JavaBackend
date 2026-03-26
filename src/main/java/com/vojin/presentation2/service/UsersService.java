package com.vojin.presentation2.service;

import com.vojin.presentation2.dto.UpdateDTO;
import com.vojin.presentation2.dto.UserDTO;

import java.util.List;

public interface UsersService {
    List<UserDTO> getAllEmployees();
    UserDTO getEmployee(Long id);
    UserDTO updateEmployee(Long id, UpdateDTO updateDTO);
    String deleteEmployee(Long id);
}
