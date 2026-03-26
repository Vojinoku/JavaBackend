package com.vojin.presentation2.dto;

import com.vojin.presentation2.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AuthResponseDTO {

    private String authToken;
    private String refreshToken;
    private String usernameOrEmail;
    private Set<Role> roles;

}
