package com.back.back.service.impl;

import com.back.back.dto.UsuarioDTO;
import com.back.back.model.Usuario;
import com.back.back.repository.UsuarioRepository;
import com.back.back.service.interfaces.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.modelmapper.ModelMapper;
import java.util.List;
import java.util.stream.Collectors;

@Service
@CrossOrigin
public class UsuarioSeriveImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public List<UsuarioDTO> getAllUsuarios() {
        return usuarioRepository
                .findAll()
                .stream()
                .map(entity -> modelMapper.map(entity, UsuarioDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public UsuarioDTO getUsuarioById(Long id) {
        Usuario entity = usuarioRepository.findById(id).orElse(null);
        return entity != null ? modelMapper.map(entity, UsuarioDTO.class) : null;
    }

    @Override
    public UsuarioDTO createUsuario(UsuarioDTO usuarioDTO) {
        Usuario entity = modelMapper.map(usuarioDTO, Usuario.class);
        return modelMapper.map(usuarioRepository.save(entity), UsuarioDTO.class);
    }

    @Override
    public UsuarioDTO updateUsuario(UsuarioDTO usuarioDTO, Long id) {
        Usuario existingEntity = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usario no encontrado"));
        existingEntity.setNombreUsuario(usuarioDTO.getNombreUsuario());
        existingEntity.setNombre(usuarioDTO.getNombre());
        existingEntity.setApellido(usuarioDTO.getApellido());
        existingEntity.setPassword(usuarioDTO.getPassword());
        existingEntity.setRol(usuarioDTO.getRol());
        existingEntity.setTareas(usuarioDTO.getTareas());

        return modelMapper.map(usuarioRepository.save(existingEntity), UsuarioDTO.class);
    }

    @Override
    public String deleteUsuario(Long id) {
        usuarioRepository.deleteById(id);
        return "Usuario con Id " + id + " eliminado correctamente";
    }
}
