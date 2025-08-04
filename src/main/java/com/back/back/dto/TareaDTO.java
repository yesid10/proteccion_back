package com.back.back.dto;

import com.back.back.model.EstadoTarea;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TareaDTO {

    private Long idTarea;
    private String titulo;
    private String descripcion;
    private EstadoTarea estado;
    private LocalDate fechaVencimiento;
}
