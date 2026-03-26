package com.vojin.presentation2.service;

import com.vojin.presentation2.dto.AuthResponseDTO;
import com.vojin.presentation2.dto.LoginDTO;
import com.vojin.presentation2.dto.RefreshDTO;
import com.vojin.presentation2.dto.RegisterDTO;

public interface AuthService {
    String register(RegisterDTO registerDTO);
    AuthResponseDTO login(LoginDTO loginDTO);
    RefreshDTO refresh(RefreshDTO refreshDTO);
}
