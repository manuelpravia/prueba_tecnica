package com.scotiabank.periferiait.infraestructure.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;

import com.scotiabank.periferiait.application.dto.AlumnoRequestDto;
import com.scotiabank.periferiait.application.dto.AlumnoResponseDto;
import com.scotiabank.periferiait.application.service.AlumnoService;
import com.scotiabank.periferiait.shared.exception.BusinessException;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@WebFluxTest(controllers = AlumnoController.class)
public class AlumnoControllerTest {
    
    @Autowired
    private WebTestClient webTestClient;

    @MockBean
    private AlumnoService alumnoService;

    @Test
    @DisplayName("POST /api/v1/alumno - registrar alumno")
    void saveAlumno() {
        AlumnoRequestDto request = new AlumnoRequestDto(1L, "Rodrigo", "Rivera", "76878987", 20, "activo");
        AlumnoResponseDto response = new AlumnoResponseDto(1L, "Rodrigo", "Rivera", "76878987", 20, "activo");

        Mockito.when(alumnoService.saveAlumno(request)).thenReturn(Mono.just(response));

        webTestClient.post()
                .uri("/api/v1/alumno")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchange()
                .expectStatus().isOk()
                .expectBody(AlumnoResponseDto.class)
                .value(alumno -> {
                    assert alumno.getDni().equals("76878987");
                    assert alumno.getNombre().equals("Rodrigo");
                });
    }

    @Test
    @DisplayName("POST /api/v1/alumno - error por alumno duplicado")
    void saveAlumnoDuplicado() {
        AlumnoRequestDto request = new AlumnoRequestDto(1L, "Rodrigo", "Rivera", "78765670", 20, "activo");

        Mockito.when(alumnoService.saveAlumno(request))
            .thenReturn(Mono.error(new BusinessException(
                "BS215", HttpStatus.CONFLICT, "El alumno ya existe")));

        webTestClient.post()
                .uri("/api/v1/alumno")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchange()
                .expectStatus().isEqualTo(409)
                .expectBody()
                .jsonPath("$.message").value(msg -> ((String) msg).contains("El alumno ya existe"));
    }    

    @Test
    @DisplayName("GET /api/v1/alumno - obtener todos los alumnos activos")
    void getAllAlumno() {
        AlumnoResponseDto alumno1 = new AlumnoResponseDto(1L, "Rodrigo", "Rivera", "78765670", 20, "activo");
        AlumnoResponseDto alumno2 = new AlumnoResponseDto(2L, "Ana", "Perez", "78765670", 22, "activo");

        Mockito.when(alumnoService.getAllAlumno()).thenReturn(Flux.just(alumno1, alumno2));

        webTestClient.get()
                .uri("/api/v1/alumno")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(AlumnoResponseDto.class)
                .hasSize(2)
                .contains(alumno1, alumno2);
    }
}
