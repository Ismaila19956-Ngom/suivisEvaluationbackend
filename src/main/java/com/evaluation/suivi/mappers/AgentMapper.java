package com.evaluation.suivi.mappers;

import com.evaluation.suivi.entities.AgentEntity;
import com.evaluation.suivi.models.AgentDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AgentMapper {
    AgentDTO toDto(AgentEntity entity);
    AgentEntity toEntity(AgentDTO dto);
    List<AgentDTO> toDtoList(List<AgentEntity> entities);
}
