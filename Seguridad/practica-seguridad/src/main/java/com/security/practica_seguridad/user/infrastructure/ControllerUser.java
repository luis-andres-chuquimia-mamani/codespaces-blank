package com.security.practica_seguridad.user.infrastructure;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.security.practica_seguridad.common.infrastructure.service.JwtService;
import com.security.practica_seguridad.user.infrastructure.dto.LoginRequestDto;
import com.security.practica_seguridad.user.infrastructure.dto.LoginResponseDto;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor

public class ControllerUser {

    private final JwtService jwtService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> getUserBy(@RequestBody LoginRequestDto loginRequestDto){

        UserDetails user = User.withDefaultPasswordEncoder()
            .username(loginRequestDto.getEmail())
            .password(loginRequestDto.getPassword())
            .roles("USER")
            .build();
        String token = jwtService.generateToken(user);
        LoginResponseDto loginResponseDto = new LoginResponseDto();
        loginResponseDto.setToken(token);
        return ResponseEntity.ok(loginResponseDto);

    }

}
