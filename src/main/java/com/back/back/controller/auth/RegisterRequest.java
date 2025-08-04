package com.back.back.controller.auth;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequest {

    private String nombreUsuario;
    private String nombre;
    private String apellido;
    private String password;
    private String rol;
}
