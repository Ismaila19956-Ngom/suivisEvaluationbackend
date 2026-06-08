package com.evaluation.suivi.mappers;

import com.evaluation.suivi.entities.RemboursementEntity;
import com.evaluation.suivi.models.RemboursementDTO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-07T00:21:48+0000",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8.0.8 (Alibaba)"
)
@Component
public class RemboursementMapperImpl implements RemboursementMapper {

    @Override
    public RemboursementDTO toDto(RemboursementEntity entity) {
        if ( entity == null ) {
            return null;
        }

        RemboursementDTO.RemboursementDTOBuilder remboursementDTO = RemboursementDTO.builder();

        remboursementDTO.id( entity.getId() );
        remboursementDTO.reference( entity.getReference() );
        remboursementDTO.date( entity.getDate() );
        remboursementDTO.echeance( entity.getEcheance() );
        remboursementDTO.montant( entity.getMontant() );

        return remboursementDTO.build();
    }

    @Override
    public RemboursementEntity toEntity(RemboursementDTO dto) {
        if ( dto == null ) {
            return null;
        }

        RemboursementEntity.RemboursementEntityBuilder remboursementEntity = RemboursementEntity.builder();

        remboursementEntity.id( dto.getId() );
        remboursementEntity.reference( dto.getReference() );
        remboursementEntity.date( dto.getDate() );
        remboursementEntity.echeance( dto.getEcheance() );
        remboursementEntity.montant( dto.getMontant() );

        return remboursementEntity.build();
    }

    @Override
    public List<RemboursementDTO> toDtoList(List<RemboursementEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<RemboursementDTO> list = new ArrayList<RemboursementDTO>( entities.size() );
        for ( RemboursementEntity remboursementEntity : entities ) {
            list.add( toDto( remboursementEntity ) );
        }

        return list;
    }
}
