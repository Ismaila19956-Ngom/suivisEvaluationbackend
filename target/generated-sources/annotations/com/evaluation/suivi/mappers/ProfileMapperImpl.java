package com.evaluation.suivi.mappers;

import com.evaluation.suivi.entities.ProfileEntity;
import com.evaluation.suivi.entities.enums.Portee;
import com.evaluation.suivi.models.ProfileDTO;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-07T00:21:47+0000",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8.0.8 (Alibaba)"
)
@Component
public class ProfileMapperImpl implements ProfileMapper {

    @Override
    public ProfileDTO toDto(ProfileEntity entity) {
        if ( entity == null ) {
            return null;
        }

        ProfileDTO.ProfileDTOBuilder profileDTO = ProfileDTO.builder();

        profileDTO.id( entity.getId() );
        profileDTO.code( entity.getCode() );
        profileDTO.libelle( entity.getLibelle() );
        if ( entity.getPortee() != null ) {
            profileDTO.portee( entity.getPortee().name() );
        }
        Collection<String> collection = entity.getPermissions();
        if ( collection != null ) {
            profileDTO.permissions( new ArrayList<String>( collection ) );
        }

        return profileDTO.build();
    }

    @Override
    public ProfileEntity toEntity(ProfileDTO dto) {
        if ( dto == null ) {
            return null;
        }

        ProfileEntity.ProfileEntityBuilder profileEntity = ProfileEntity.builder();

        profileEntity.id( dto.getId() );
        profileEntity.code( dto.getCode() );
        profileEntity.libelle( dto.getLibelle() );
        if ( dto.getPortee() != null ) {
            profileEntity.portee( Enum.valueOf( Portee.class, dto.getPortee() ) );
        }
        Collection<String> collection = dto.getPermissions();
        if ( collection != null ) {
            profileEntity.permissions( new ArrayList<String>( collection ) );
        }

        return profileEntity.build();
    }

    @Override
    public List<ProfileDTO> toDtoList(List<ProfileEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<ProfileDTO> list = new ArrayList<ProfileDTO>( entities.size() );
        for ( ProfileEntity profileEntity : entities ) {
            list.add( toDto( profileEntity ) );
        }

        return list;
    }
}
