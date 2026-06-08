package com.evaluation.suivi.mappers;

import com.evaluation.suivi.entities.UserEntity;
import com.evaluation.suivi.models.UserDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {AgentMapper.class, ProfileMapper.class})
public interface UserMapper {
    UserDTO toDto(UserEntity entity);
    UserEntity toEntity(UserDTO dto);
    List<UserDTO> toDtoList(List<UserEntity> entities);
}
