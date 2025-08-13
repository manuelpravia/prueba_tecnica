package com.scotiabank.periferiait.application.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import com.scotiabank.periferiait.application.dto.AlumnoRequestDto;
import com.scotiabank.periferiait.application.mapper.AlumnoApplicationMapperImpl;
import com.scotiabank.periferiait.domain.model.Alumno;
import com.scotiabank.periferiait.domain.repository.AlumnoRepository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

@ExtendWith(MockitoExtension.class)
public class AlumnoServiceImplTest {
    
    @Mock
    private AlumnoRepository alumnoRepository;
    @Spy
    private AlumnoApplicationMapperImpl alumnoApplicationMapper;
    @InjectMocks
    private AlumnoServiceImpl alumnoService;
    
    @Test
    @DisplayName("Registrar un alumno exitosamente")
    void registerAlumno() {
        Alumno alumno = new Alumno();
        alumno.setId(1L);
        alumno.setNombre("Rodrigo");
        alumno.setApellido("Rivera");
        alumno.setEdad(20);
        alumno.setEstado("activo");

        when(alumnoRepository.findById(1L)).thenReturn(Mono.empty());
        when(alumnoRepository.save(new Alumno(null, "Rodrigo", "Rivera", 20, "activo")))
            .thenReturn(Mono.just(alumno));

        StepVerifier.create(alumnoService.saveAlumno(new AlumnoRequestDto(1L, "Rodrigo", "Rivera", 20, "activo")))
                .assertNext(alumnoResponseDto -> {
                    assertEquals(alumno.getId(), alumnoResponseDto.getId());
                    assertEquals(alumno.getNombre(), alumnoResponseDto.getNombre());
                })
                .verifyComplete();
    }

    @Test
    @DisplayName("No permite registrar un alumno con id existente")
    void exceptionRegisterAlumno() {
        Alumno alumno = new Alumno();
        alumno.setId(1L);
        alumno.setNombre("Rodrigo");
        alumno.setApellido("Rivera");
        alumno.setEdad(20);
        alumno.setEstado("activo");

        when(alumnoRepository.findById(anyLong())).thenReturn(Mono.just(alumno));

        StepVerifier.create(alumnoService.saveAlumno(new AlumnoRequestDto(1L, "Rodrigo", "Rivera", 20, "activo")))
                .expectErrorSatisfies(error -> {
                    assert error instanceof com.scotiabank.periferiait.shared.exception.BusinessException;
                    assert error.getMessage().contains("El alumno ya existe");
                })
                .verify();
    }    


    @Test
    @DisplayName("Obtener todos los alumnos activos")
    void getAllAlumnoActivos() {
        Alumno alumno1 = new Alumno(1L, "Rodrigo", "Rivera", 20, "activo");
        Alumno alumno2 = new Alumno(2L, "Ana", "Perez", 22, "activo");

        when(alumnoRepository.findAllActivos()).thenReturn(Flux.just(alumno1, alumno2));

        StepVerifier.create(alumnoService.getAllAlumno())
            .expectNextMatches(dto -> dto.getId().equals(1L) && dto.getNombre().equals("Rodrigo"))
            .expectNextMatches(dto -> dto.getId().equals(2L) && dto.getNombre().equals("Ana"))
            .verifyComplete();
    }

}
