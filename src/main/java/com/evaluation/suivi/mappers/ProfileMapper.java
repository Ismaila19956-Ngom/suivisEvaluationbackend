package com.evaluation.suivi.mappers;

import com.evaluation.suivi.entities.ProfileEntity;
import com.evaluation.suivi.models.ProfileDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProfileMapper {
    ProfileDTO toDto(ProfileEntity entity);
    ProfileEntity toEntity(ProfileDTO dto);
    List<ProfileDTO> toDtoList(List<ProfileEntity> entities);
}
