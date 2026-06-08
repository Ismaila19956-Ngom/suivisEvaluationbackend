package com.evaluation.suivi.mappers;

import com.evaluation.suivi.entities.SecteurEntity;
import com.evaluation.suivi.models.SecteurDTO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-07T00:21:47+0000",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8.0.8 (Alibaba)"
)
@Component
public class SecteurMapperImpl implements SecteurMapper {

    @Override
    public SecteurDTO toDto(SecteurEntity entity) {
        if ( entity == null ) {
            return null;
        }

        SecteurDTO.SecteurDTOBuilder secteurDTO = SecteurDTO.builder();

        secteurDTO.id( entity.getId() );
        secteurDTO.nom( entity.getNom() );
        secteurDTO.description( entity.getDescription() );
        secteurDTO.actif( entity.isActif() );
        secteurDTO.montantPret( entity.getMontantPret() );

        return secteurDTO.build();
    }

    @Override
    public SecteurEntity toEntity(SecteurDTO dto) {
        if ( dto == null ) {
            return null;
        }

        SecteurEntity.SecteurEntityBuilder secteurEntity = SecteurEntity.builder();

        secteurEntity.id( dto.getId() );
        secteurEntity.nom( dto.getNom() );
        secteurEntity.description( dto.getDescription() );
        secteurEntity.actif( dto.isActif() );
        if ( dto.getMontantPret() != null ) {
            secteurEntity.montantPret( dto.getMontantPret() );
        }

        return secteurEntity.build();
    }

    @Override
    public List<SecteurDTO> toDtoList(List<SecteurEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<SecteurDTO> list = new ArrayList<SecteurDTO>( entities.size() );
        for ( SecteurEntity secteurEntity : entities ) {
            list.add( toDto( secteurEntity ) );
        }

        return list;
    }

    @Override
    public List<SecteurEntity> toEntityList(List<SecteurDTO> dtos) {
        if ( dtos == null ) {
            return null;
        }

        List<SecteurEntity> list = new ArrayList<SecteurEntity>( dtos.size() );
        for ( SecteurDTO secteurDTO : dtos ) {
            list.add( toEntity( secteurDTO ) );
        }

        return list;
    }
}
