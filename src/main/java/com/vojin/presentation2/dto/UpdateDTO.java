package com.vojin.presentation2.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UpdateDTO {
    private String password;
    private String confirmPassword;
    private String username;
    private Long departmentId;
}
