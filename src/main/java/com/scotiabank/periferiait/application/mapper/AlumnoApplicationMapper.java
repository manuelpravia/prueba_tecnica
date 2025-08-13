package com.scotiabank.periferiait.application.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.scotiabank.periferiait.application.dto.AlumnoRequestDto;
import com.scotiabank.periferiait.application.dto.AlumnoResponseDto;
import com.scotiabank.periferiait.domain.model.Alumno;

@Mapper(componentModel = "spring",
 nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface AlumnoApplicationMapper {

 
    AlumnoResponseDto toAlumnoResponseDto(Alumno alumno);

    @Mapping(target = "id", ignore = true)
    Alumno toAlumno(AlumnoRequestDto alumnoRequestDto);
}
