package com.evaluation.suivi.mappers;

import com.evaluation.suivi.entities.SecteurEntity;
import com.evaluation.suivi.entities.SubventionEntity;
import com.evaluation.suivi.models.SubventionDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface SubventionMapper {

    @Mapping(target = "secteursEligibles", source = "secteursEligibles", qualifiedByName = "secteursToIds")
    SubventionDTO toDto(SubventionEntity entity);

    @Mapping(target = "secteursEligibles", ignore = true) // Will load manually in service
    SubventionEntity toEntity(SubventionDTO dto);

    List<SubventionDTO> toDtoList(List<SubventionEntity> entities);

    @Named("secteursToIds")
    default Set<Long> secteursToIds(Set<SecteurEntity> secteurs) {
        if (secteurs == null) {
            return Collections.emptySet();
        }
        return secteurs.stream().map(SecteurEntity::getId).collect(Collectors.toSet());
    }
}
