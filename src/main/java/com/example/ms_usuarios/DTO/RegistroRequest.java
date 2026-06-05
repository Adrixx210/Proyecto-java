package com.example.ms_usuarios.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegistroRequest {

    @NotBlank (message = "el nombre es obligatorio")
    private String nombre;

    @Email(message = "ingresa un correo valido")
    @NotBlank(message = "el correo es obligatorio")
    private String email;

    @NotBlank(message = "la contraseña es obligatoria")
    private String password;

    @NotBlank(message = "el rol es obligatorio")
    private String rol;
}
