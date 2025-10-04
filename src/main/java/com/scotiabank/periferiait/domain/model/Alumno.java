package com.scotiabank.periferiait.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table("alumno")
public class Alumno {
    @Id
    private Long id;
    private String nombre;
    private String apellido;
    private String dni;
    private Integer edad;
    private String estado;
}
