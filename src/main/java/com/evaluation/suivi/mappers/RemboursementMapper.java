package com.evaluation.suivi.mappers;

import com.evaluation.suivi.entities.RemboursementEntity;
import com.evaluation.suivi.models.RemboursementDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RemboursementMapper {
    RemboursementDTO toDto(RemboursementEntity entity);
    RemboursementEntity toEntity(RemboursementDTO dto);
    List<RemboursementDTO> toDtoList(List<RemboursementEntity> entities);
}
