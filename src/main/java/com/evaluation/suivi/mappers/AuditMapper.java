package com.evaluation.suivi.mappers;

import com.evaluation.suivi.entities.AuditEntity;
import com.evaluation.suivi.models.AuditDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AuditMapper {
    AuditDTO toDto(AuditEntity entity);
    AuditEntity toEntity(AuditDTO dto);
    List<AuditDTO> toDtoList(List<AuditEntity> entities);
}
