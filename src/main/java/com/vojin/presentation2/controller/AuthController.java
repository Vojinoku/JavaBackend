package com.vojin.presentation2.controller;

import com.vojin.presentation2.dto.AuthResponseDTO;
import com.vojin.presentation2.dto.LoginDTO;
import com.vojin.presentation2.dto.RefreshDTO;
import com.vojin.presentation2.dto.RegisterDTO;
import com.vojin.presentation2.service.AuthService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
public class AuthController {

    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterDTO registerDTO){
        System.out.println("DEP ID: " + registerDTO.getDepartmentId());
        String response = authService.register(registerDTO);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody LoginDTO loginDTO){
        AuthResponseDTO response = authService.login(loginDTO);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/refresh")
    public ResponseEntity<RefreshDTO> refresh(@RequestBody RefreshDTO refreshDTO){
        RefreshDTO response = authService.refresh(refreshDTO);
        return ResponseEntity.ok(response);
    }

}
