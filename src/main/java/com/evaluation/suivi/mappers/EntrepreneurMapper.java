package com.evaluation.suivi.mappers;

import com.evaluation.suivi.entities.EntrepreneurEntity;
import com.evaluation.suivi.models.EntrepreneurDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {VisiteMapper.class, RemboursementMapper.class})
public interface EntrepreneurMapper {

    @Mapping(target = "incubation", expression = "java(mapIncubation(entity))")
    EntrepreneurDTO toDto(EntrepreneurEntity entity);

    @Mapping(target = "incubationMentorat", expression = "java(dto.getIncubation() != null ? com.evaluation.suivi.entities.enums.EtatIncubation.fromValue(dto.getIncubation().getMentorat()) : null)")
    @Mapping(target = "incubationVisite", expression = "java(dto.getIncubation() != null ? com.evaluation.suivi.entities.enums.EtatIncubation.fromValue(dto.getIncubation().getVisiteEntreprise()) : null)")
    @Mapping(target = "visites", ignore = true)
    @Mapping(target = "remboursements", ignore = true)
    EntrepreneurEntity toEntity(EntrepreneurDTO dto);

    List<EntrepreneurDTO> toDtoList(List<EntrepreneurEntity> entities);

    default EntrepreneurDTO.Incubation mapIncubation(EntrepreneurEntity entity) {
        if (entity == null) return null;
        return EntrepreneurDTO.Incubation.builder()
                .mentorat(entity.getIncubationMentorat() != null ? entity.getIncubationMentorat().getValue() : null)
                .visiteEntreprise(entity.getIncubationVisite() != null ? entity.getIncubationVisite().getValue() : null)
                .build();
    }
}
