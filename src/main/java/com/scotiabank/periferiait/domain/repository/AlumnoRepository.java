package com.scotiabank.periferiait.domain.repository;

import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

import com.scotiabank.periferiait.domain.model.Alumno;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface AlumnoRepository extends ReactiveCrudRepository<Alumno,Long>{
    
    @Query("SELECT * FROM alumno WHERE estado = 'activo'")
    Flux<Alumno> findAllActivos();

    @Query("SELECT * FROM alumno WHERE dni = :dni")
    Mono<Alumno> findAlumnoByDni(String dni);
}
