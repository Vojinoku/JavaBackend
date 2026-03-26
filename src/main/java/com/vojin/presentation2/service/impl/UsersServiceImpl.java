package com.vojin.presentation2.service.impl;

import com.vojin.presentation2.dto.UpdateDTO;
import com.vojin.presentation2.dto.UserDTO;
import com.vojin.presentation2.entity.Department;
import com.vojin.presentation2.entity.User;
import com.vojin.presentation2.exception.BadRequestException;
import com.vojin.presentation2.exception.ResourceNotFoundException;
import com.vojin.presentation2.repository.DepartmentRepository;
import com.vojin.presentation2.repository.UsersRepository;
import com.vojin.presentation2.service.UsersService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UsersServiceImpl implements UsersService {

    private UsersRepository usersRepository;
    private ModelMapper modelMapper;
    private PasswordEncoder passwordEncoder;
    private DepartmentRepository departmentRepository;


    @Override
    public List<UserDTO> getAllEmployees() {
        List<User> users =  usersRepository.findAll();
        return users.stream().map(user->modelMapper.map(user,UserDTO.class)).toList();
    }

    @Override
    public UserDTO getEmployee(Long id) {
        User user = usersRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Employee with that id does not exist"));
        return modelMapper.map(user,UserDTO.class);
    }

    @Override
    public UserDTO updateEmployee(Long id, UpdateDTO updateDTO) {
        User userToChange = usersRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException(("Employee with that id does not exist")));
        String password = updateDTO.getPassword();
        String confirmPassword = updateDTO.getConfirmPassword();

        if(password == null){
            userToChange.setPassword(userToChange.getPassword());
        } else if(password.equals(confirmPassword)){
            userToChange.setPassword(passwordEncoder.encode(password));
        }else{
            throw new BadRequestException("Passwords don't match");
        }
        if(!usersRepository.existsByUsername(updateDTO.getUsername())){
            userToChange.setUsername(updateDTO.getUsername());
        }
        Department department = departmentRepository.findById(updateDTO.getDepartmentId())
                .orElseThrow(()->new ResourceNotFoundException("Department with id "+updateDTO.getDepartmentId()+" doesn't exist"));
        userToChange.setDepartment(department);
        User savedUser = usersRepository.save(userToChange);
        return modelMapper.map(savedUser,UserDTO.class);
    }

    @Override
    public String deleteEmployee(Long id) {
        User userToDelete = usersRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Employee with that id does not exist"));
        usersRepository.delete(userToDelete);
        return "Employee deleted successfully";
    }
}
