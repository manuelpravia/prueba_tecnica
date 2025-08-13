package com.scotiabank.periferiait.application.service;

import com.scotiabank.periferiait.application.dto.AlumnoRequestDto;
import com.scotiabank.periferiait.application.dto.AlumnoResponseDto;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AlumnoService {
    
    Flux<AlumnoResponseDto> getAllAlumno();

    Mono<AlumnoResponseDto> saveAlumno(AlumnoRequestDto alumnoRequestDto);
}
