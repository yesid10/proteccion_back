package com.back.back.service.interfaces;

import com.back.back.dto.TareaDTO;

import java.util.List;

public interface TareaService {
    TareaDTO crearTarea(Long usuarioId, TareaDTO tareaDTO);
    List<TareaDTO> listarTareasPorUsuario(Long usuarioId);
    TareaDTO actualizarTarea(Long tareaId, TareaDTO tareaDTO);
    void eliminarTarea(Long tareaId);
}
