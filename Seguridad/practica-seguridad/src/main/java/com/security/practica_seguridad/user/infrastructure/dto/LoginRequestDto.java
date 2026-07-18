package com.security.practica_seguridad.user.infrastructure.dto;

import lombok.Data;

@Data
public class LoginRequestDto {

    private String email;
    private String password;
    
}
