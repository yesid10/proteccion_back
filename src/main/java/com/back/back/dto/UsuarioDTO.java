package com.back.back.dto;

import com.back.back.model.Rol;
import com.back.back.model.Tarea;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioDTO {

    private Long id;
    private String nombreUsuario;
    private String nombre;
    private String apellido;
    private String password;
    private Rol rol;
    private List<Tarea> tareas;

}
