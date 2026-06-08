package com.evaluation.suivi.mappers;

import com.evaluation.suivi.entities.VisiteEntity;
import com.evaluation.suivi.models.VisiteDTO;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VisiteMapper {
    VisiteDTO toDto(VisiteEntity entity);
    VisiteEntity toEntity(VisiteDTO dto);
    List<VisiteDTO> toDtoList(List<VisiteEntity> entities);
    void updateEntityFromDto(VisiteDTO dto, @MappingTarget VisiteEntity entity);
}
