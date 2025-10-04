package com.scotiabank.periferiait.application.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AlumnoResponseDto {
    private Long id;
    private String nombre;
    private String apellido;
    private String dni;
    private Integer edad;
    private String estado;
}
