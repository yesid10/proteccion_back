package com.back.back.service.impl;

import com.back.back.dto.TareaDTO;
import com.back.back.model.Tarea;
import com.back.back.model.Usuario;
import com.back.back.repository.TareaRepository;
import com.back.back.repository.UsuarioRepository;
import com.back.back.service.interfaces.TareaService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;
import java.util.stream.Collectors;

@Service
@CrossOrigin
public class TareaServiceImpl implements TareaService {

    @Autowired
    private TareaRepository tareaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ModelMapper modelMapper;


    @Override
    public TareaDTO crearTarea(Long usuarioId, TareaDTO tareaDTO) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Tarea tarea = modelMapper.map(tareaDTO, Tarea.class);
        tarea.setUsuario(usuario);
        Tarea tareaGuardada = tareaRepository.save(tarea);

        return modelMapper.map(tareaGuardada, TareaDTO.class);
    }

    @Override
    public List<TareaDTO> listarTareasPorUsuario(Long usuarioId) {
        List<Tarea> tareas = tareaRepository.findByUsuarioId(usuarioId);
        return tareas.stream()
                .map(tarea -> modelMapper.map(tarea, TareaDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public TareaDTO actualizarTarea(Long tareaId, TareaDTO tareaDTO) {
        Tarea tarea = tareaRepository.findById(tareaId)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));

        tarea.setTitulo(tareaDTO.getTitulo());
        tarea.setDescripcion(tareaDTO.getDescripcion());
        tarea.setEstado(tareaDTO.getEstado());
        tarea.setFechaVencimiento(tareaDTO.getFechaVencimiento());

        return modelMapper.map(tareaRepository.save(tarea), TareaDTO.class);
    }

    @Override
    public void eliminarTarea(Long tareaId) {
        tareaRepository.deleteById(tareaId);
    }
}
