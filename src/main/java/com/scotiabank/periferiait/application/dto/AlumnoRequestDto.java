package com.scotiabank.periferiait.application.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AlumnoRequestDto {

    @NotNull(message = "ID cannot be null")
    private Long id;

    @NotBlank(message = "Nombre cannot be blank")
    private String nombre;

    @NotBlank(message = "Apellido cannot be blank")
    private String apellido;

    @NotNull(message = "Edad cannot be null")
    @Min(value = 1, message = "Edad must be greater than 0")
    @Max(value = 120, message = "Edad must be less than or equal to 120")
    private Integer edad;

    @NotBlank(message = "Estado cannot be blank")
    @Pattern(regexp = "^(activo|inactivo)$", message = "Estado must be either 'activo' or 'inactivo'")
    private String estado;
}
