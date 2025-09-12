package com.scotiabank.periferiait.infraestructure.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.scotiabank.periferiait.application.dto.AlumnoRequestDto;
import com.scotiabank.periferiait.application.dto.AlumnoResponseDto;
import com.scotiabank.periferiait.application.service.AlumnoService;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/alumno")
@Slf4j
public class AlumnoController {

    @Autowired
    private AlumnoService alumnoService;


    @GetMapping
    public Flux<AlumnoResponseDto> getAllAlumno(){
        return alumnoService.getAllAlumno();
    }

    @PostMapping
    public Mono<ResponseEntity<AlumnoResponseDto>> saveAlumno(@Valid @RequestBody AlumnoRequestDto alumnoRequestDto){
        log.info("Registrando alumno: acontroller");
        return alumnoService.saveAlumno(alumnoRequestDto)
        .map(ResponseEntity::ok);
    }
}



