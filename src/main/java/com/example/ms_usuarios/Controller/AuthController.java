package com.example.ms_usuarios.Controller;

import com.example.ms_usuarios.DTO.AuthResponse;
import com.example.ms_usuarios.DTO.LoginRequest;
import com.example.ms_usuarios.DTO.RegistroRequest;
import com.example.ms_usuarios.Service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public AuthResponse registrar(@Valid @RequestBody RegistroRequest request){
        return authService.registrar(request);
    }


    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request){
        return authService.login(request);
    }


}
