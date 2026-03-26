package com.vojin.presentation2.service.impl;

import com.vojin.presentation2.dto.*;
import com.vojin.presentation2.entity.Department;
import com.vojin.presentation2.entity.Role;
import com.vojin.presentation2.entity.User;
import com.vojin.presentation2.exception.BadRequestException;
import com.vojin.presentation2.exception.DuplicateException;
import com.vojin.presentation2.exception.ResourceNotFoundException;
import com.vojin.presentation2.repository.DepartmentRepository;
import com.vojin.presentation2.repository.RoleRepository;
import com.vojin.presentation2.repository.UsersRepository;
import com.vojin.presentation2.security.JwtTokenProvider;
import com.vojin.presentation2.service.AuthService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
@AllArgsConstructor
public class AuthServiceImpl implements AuthService {

    private UsersRepository usersRepository;
    private RoleRepository roleRepository;
    private AuthenticationManager authenticationManager;
    private JwtTokenProvider jwtTokenProvider;
    private PasswordEncoder passwordEncoder;
    private DepartmentRepository departmentRepository;


    @Override
    public String register(RegisterDTO registerDTO) {
        if(registerDTO != null){
            String username = registerDTO.getUsername();
            String email = registerDTO.getEmail();
            if(usersRepository.existsByEmail(email)){
                throw new DuplicateException("User with email "+email+" already exists");
            }
            if(usersRepository.existsByUsername(username)){
                throw new DuplicateException("User with username "+username+" already exists");
            }
            User user = new User();
            user.setFirstName(registerDTO.getFirstName());
            user.setLastName(registerDTO.getLastName());
            user.setEmail(registerDTO.getEmail());
            user.setUsername(registerDTO.getUsername());
            user.setPassword(passwordEncoder.encode(registerDTO.getPassword()));

            Department department = departmentRepository.findById(registerDTO.getDepartmentId())
                    .orElseThrow(()->new ResourceNotFoundException("Department with id "+registerDTO.getDepartmentId()+" doesn't exist"));
            user.setDepartment(department);
            Set<Role> roles = new HashSet<>();
            Role role = roleRepository.findByName("ROLE_USER");
            roles.add(role);
            user.setRoles(roles);

            usersRepository.save(user);
           return "User registered successfully!";
        }else {
            throw  new BadRequestException("User details are missing!");
        }
    }

    @Override
    public AuthResponseDTO login(LoginDTO loginDTO) {
        Authentication authentication = new UsernamePasswordAuthenticationToken(loginDTO.getUsernameOrEmail(),loginDTO.getPassword());
        authenticationManager.authenticate(authentication);
        SecurityContextHolder.getContext().setAuthentication(authentication);

        User user = usersRepository.findByUsernameOrEmail(loginDTO.getUsernameOrEmail(), loginDTO.getUsernameOrEmail())
                .orElseThrow(()->new ResourceNotFoundException("User with those credentials doesn't exist"));

        String token = jwtTokenProvider.generateToken(authentication);
        String refreshToken = jwtTokenProvider.generateRefreshToken(authentication);
        Set<Role> roles = user.getRoles();
        return new AuthResponseDTO(token, refreshToken, loginDTO.getUsernameOrEmail(), roles);
    }

    @Override
    public RefreshDTO refresh(RefreshDTO refreshDTO) {
        return null;
    }
}
