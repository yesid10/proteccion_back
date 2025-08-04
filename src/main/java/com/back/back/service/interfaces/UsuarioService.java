package com.back.back.service.interfaces;

import com.back.back.dto.UsuarioDTO;

import java.util.List;

public interface UsuarioService {

    //Mostrar todos los usuarios
    public List<UsuarioDTO> getAllUsuarios();

    //Mostrar un usuario por ID
    public UsuarioDTO getUsuarioById(Long id);

    //Crear un usuario
    public UsuarioDTO createUsuario(UsuarioDTO usuarioDTO);

    //Eaditar un usuario
    public UsuarioDTO updateUsuario(UsuarioDTO usuarioDTO, Long id);

    //Eliminar un usuario
    public String deleteUsuario(Long id);
}
