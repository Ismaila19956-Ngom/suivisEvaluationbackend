package com.evaluation.suivi.mappers;

import com.evaluation.suivi.entities.ParametreEntity;
import com.evaluation.suivi.models.ParametreDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ParametreMapper {
    @org.mapstruct.Mapping(source = "parent.id", target = "parentId")
    ParametreDTO toDto(ParametreEntity entity);
    
    @org.mapstruct.Mapping(source = "parentId", target = "parent.id")
    ParametreEntity toEntity(ParametreDTO dto);
    
    List<ParametreDTO> toDtoList(List<ParametreEntity> entities);
}
