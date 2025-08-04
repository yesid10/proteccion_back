package com.back.back.controller;

import com.back.back.dto.TareaDTO;
import com.back.back.service.interfaces.TareaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/tareas")
public class TareaController {

    @Autowired
    private TareaService tareaService;

    @PostMapping("/usuario/{usuarioId}")
    public ResponseEntity<TareaDTO> crearTarea(@PathVariable Long usuarioId, @RequestBody TareaDTO tareaDTO) {
        return new ResponseEntity<>(tareaService.crearTarea(usuarioId, tareaDTO), HttpStatus.CREATED);
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<TareaDTO>> listarTareas(@PathVariable Long usuarioId) {
        return new ResponseEntity<>(tareaService.listarTareasPorUsuario(usuarioId), HttpStatus.OK);
    }

    @PutMapping("/{tareaId}")
    public ResponseEntity<TareaDTO> actualizarTarea(@PathVariable Long tareaId, @RequestBody TareaDTO tareaDTO) {
        return new ResponseEntity<>(tareaService.actualizarTarea(tareaId, tareaDTO), HttpStatus.OK);
    }

    @DeleteMapping("/{tareaId}")
    public ResponseEntity<Void> eliminarTarea(@PathVariable Long tareaId) {
        tareaService.eliminarTarea(tareaId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
