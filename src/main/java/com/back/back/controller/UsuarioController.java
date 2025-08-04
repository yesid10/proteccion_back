package com.back.back.controller;

import com.back.back.dto.UsuarioDTO;
import com.back.back.service.interfaces.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    //Find all usuarios
    @GetMapping("/usuarios")
    public ResponseEntity<List<UsuarioDTO>> getAllUsuarios(){
        return new ResponseEntity<>(this.usuarioService.getAllUsuarios(), HttpStatus.OK);
    }

    //Find usuario by id
    @GetMapping("/usuarios/{id}")
    public ResponseEntity<UsuarioDTO> findOneUsuario(@PathVariable Long id) {
        return new ResponseEntity<>(this.usuarioService.getUsuarioById(id), HttpStatus.OK) ;
    }

    //Crear un Usuario
    @PostMapping("/crear")
    public ResponseEntity<UsuarioDTO> crearUsuario(@RequestBody UsuarioDTO usuarioDTO){
        return new ResponseEntity<>(this.usuarioService.createUsuario(usuarioDTO), HttpStatus.CREATED) ;
    }

    //Update Usuario
    @PutMapping("update/{id}")
    public ResponseEntity<UsuarioDTO> updateUsuario(@RequestBody UsuarioDTO usuarioDTO, @PathVariable Long id){
        return new ResponseEntity<>(this.usuarioService.updateUsuario(usuarioDTO, id), HttpStatus.CREATED) ;
    }

    //Delete Usuario
    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteUsuario(@PathVariable Long id){
        return new ResponseEntity<>(this.usuarioService.deleteUsuario(id), HttpStatus.OK) ;
    }
}
