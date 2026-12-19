package com.academia.academia_api.mappings;

import com.academia.academia_api.DTOs.MatriculaCreateDTO;
import com.academia.academia_api.DTOs.MatriculaResponseDTO;
import com.academia.academia_api.entity.Matricula;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MatriculaMapper {

    MatriculaResponseDTO toResponseDTO(Matricula matricula);

    @Mapping(target = "matricula", ignore = true)
    @Mapping(target = "plano", ignore = true)
    @Mapping(target = "planoAgendado", ignore = true)
    @Mapping(target = "aluno", ignore = true)
    @Mapping(target = "ativa", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "dataVencimento", ignore = true)
    @Mapping(target = "dataBloqueio", ignore = true)
    @Mapping(target = "pagamentos", ignore = true)
    Matricula toEntity(MatriculaCreateDTO dto);
}
