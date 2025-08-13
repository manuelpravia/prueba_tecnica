package com.scotiabank.periferiait.application.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.scotiabank.periferiait.application.dto.AlumnoRequestDto;
import com.scotiabank.periferiait.application.dto.AlumnoResponseDto;
import com.scotiabank.periferiait.application.mapper.AlumnoApplicationMapper;
import com.scotiabank.periferiait.application.service.AlumnoService;
import com.scotiabank.periferiait.domain.repository.AlumnoRepository;
import com.scotiabank.periferiait.shared.exception.BusinessException;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class AlumnoServiceImpl implements AlumnoService{

    @Autowired
    private AlumnoRepository alumnoRepository;

    @Autowired
    private AlumnoApplicationMapper alumnoApplicationMapper;
    
    public Flux<AlumnoResponseDto> getAllAlumno(){

        //return alumnoRepository.findAll()
        return alumnoRepository.findAllActivos()
        .map(alumnoApplicationMapper::toAlumnoResponseDto);
    }


    public Mono<AlumnoResponseDto> saveAlumno(AlumnoRequestDto alumnoRequestDto) {
        return alumnoRepository.findById(alumnoRequestDto.getId())
            .flatMap(existing -> Mono.<AlumnoResponseDto>error(
                new BusinessException("BS215", HttpStatus.CONFLICT, "El alumno ya existe")))
            .switchIfEmpty(
                Mono.just(alumnoRequestDto)
                    .map(alumnoApplicationMapper::toAlumno)
                    .flatMap(alumnoRepository::save)
                    .map(alumnoApplicationMapper::toAlumnoResponseDto)
            );
    }

    /*public Mono<Void> saveAlumnoxd(AlumnoRequestDto alumnoRequestDto) {
        return alumnoRepository.findById(alumnoRequestDto.getId())
            .flatMap(existing -> Mono.<AlumnoResponseDto>error(
                new ResponseStatusException(HttpStatus.CONFLICT, "El alumno ya existe")))
            .switchIfEmpty(
                Mono.just(alumnoRequestDto)
                    .map(alumnoApplicationMapper::toAlumno)
                    .flatMap(alumnoRepository::save)
                    .map(alumnoApplicationMapper::toAlumnoResponseDto)
            ).then();
    }*/


}
