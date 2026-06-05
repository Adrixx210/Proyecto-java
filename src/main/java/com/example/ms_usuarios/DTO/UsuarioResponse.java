package com.example.ms_usuarios.DTO;

import lombok.Data;

@Data
public class UsuarioResponse {

    private Integer id;
    private String nombre;
    private String email;
    private String rol;

}
