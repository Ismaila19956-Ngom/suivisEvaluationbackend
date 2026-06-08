package com.evaluation.suivi.mappers;

import com.evaluation.suivi.entities.SubventionEntity;
import com.evaluation.suivi.models.SubventionDTO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-07T00:21:46+0000",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8.0.8 (Alibaba)"
)
@Component
public class SubventionMapperImpl implements SubventionMapper {

    @Override
    public SubventionDTO toDto(SubventionEntity entity) {
        if ( entity == null ) {
            return null;
        }

        SubventionDTO.SubventionDTOBuilder subventionDTO = SubventionDTO.builder();

        subventionDTO.secteursEligibles( secteursToIds( entity.getSecteursEligibles() ) );
        subventionDTO.id( entity.getId() );
        subventionDTO.annee( entity.getAnnee() );
        subventionDTO.budgetGlobal( entity.getBudgetGlobal() );
        subventionDTO.statut( entity.getStatut() );

        return subventionDTO.build();
    }

    @Override
    public SubventionEntity toEntity(SubventionDTO dto) {
        if ( dto == null ) {
            return null;
        }

        SubventionEntity.SubventionEntityBuilder subventionEntity = SubventionEntity.builder();

        subventionEntity.id( dto.getId() );
        subventionEntity.annee( dto.getAnnee() );
        subventionEntity.budgetGlobal( dto.getBudgetGlobal() );
        subventionEntity.statut( dto.getStatut() );

        return subventionEntity.build();
    }

    @Override
    public List<SubventionDTO> toDtoList(List<SubventionEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<SubventionDTO> list = new ArrayList<SubventionDTO>( entities.size() );
        for ( SubventionEntity subventionEntity : entities ) {
            list.add( toDto( subventionEntity ) );
        }

        return list;
    }
}
