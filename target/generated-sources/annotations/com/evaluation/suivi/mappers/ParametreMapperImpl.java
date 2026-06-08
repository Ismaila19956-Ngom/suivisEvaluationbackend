package com.evaluation.suivi.mappers;

import com.evaluation.suivi.entities.ParametreEntity;
import com.evaluation.suivi.models.ParametreDTO;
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
public class ParametreMapperImpl implements ParametreMapper {

    @Override
    public ParametreDTO toDto(ParametreEntity entity) {
        if ( entity == null ) {
            return null;
        }

        ParametreDTO.ParametreDTOBuilder parametreDTO = ParametreDTO.builder();

        parametreDTO.parentId( entityParentId( entity ) );
        parametreDTO.id( entity.getId() );
        parametreDTO.type( entity.getType() );
        parametreDTO.code( entity.getCode() );
        parametreDTO.libelle( entity.getLibelle() );
        parametreDTO.actif( entity.isActif() );

        return parametreDTO.build();
    }

    @Override
    public ParametreEntity toEntity(ParametreDTO dto) {
        if ( dto == null ) {
            return null;
        }

        ParametreEntity.ParametreEntityBuilder parametreEntity = ParametreEntity.builder();

        parametreEntity.parent( parametreDTOToParametreEntity( dto ) );
        parametreEntity.id( dto.getId() );
        parametreEntity.type( dto.getType() );
        parametreEntity.code( dto.getCode() );
        parametreEntity.libelle( dto.getLibelle() );
        parametreEntity.actif( dto.isActif() );

        return parametreEntity.build();
    }

    @Override
    public List<ParametreDTO> toDtoList(List<ParametreEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<ParametreDTO> list = new ArrayList<ParametreDTO>( entities.size() );
        for ( ParametreEntity parametreEntity : entities ) {
            list.add( toDto( parametreEntity ) );
        }

        return list;
    }

    private Long entityParentId(ParametreEntity parametreEntity) {
        if ( parametreEntity == null ) {
            return null;
        }
        ParametreEntity parent = parametreEntity.getParent();
        if ( parent == null ) {
            return null;
        }
        Long id = parent.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    protected ParametreEntity parametreDTOToParametreEntity(ParametreDTO parametreDTO) {
        if ( parametreDTO == null ) {
            return null;
        }

        ParametreEntity.ParametreEntityBuilder parametreEntity = ParametreEntity.builder();

        parametreEntity.id( parametreDTO.getParentId() );

        return parametreEntity.build();
    }
}
