package com.evaluation.suivi.mappers;

import com.evaluation.suivi.entities.SecteurEntity;
import com.evaluation.suivi.models.SecteurDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SecteurMapper {
    SecteurDTO toDto(SecteurEntity entity);
    SecteurEntity toEntity(SecteurDTO dto);
    List<SecteurDTO> toDtoList(List<SecteurEntity> entities);
    List<SecteurEntity> toEntityList(List<SecteurDTO> dtos);
}
