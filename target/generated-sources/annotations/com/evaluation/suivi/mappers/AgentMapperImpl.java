package com.evaluation.suivi.mappers;

import com.evaluation.suivi.entities.AgentEntity;
import com.evaluation.suivi.entities.enums.Sexe;
import com.evaluation.suivi.models.AgentDTO;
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
public class AgentMapperImpl implements AgentMapper {

    @Override
    public AgentDTO toDto(AgentEntity entity) {
        if ( entity == null ) {
            return null;
        }

        AgentDTO.AgentDTOBuilder agentDTO = AgentDTO.builder();

        agentDTO.id( entity.getId() );
        agentDTO.matricule( entity.getMatricule() );
        agentDTO.nom( entity.getNom() );
        agentDTO.prenom( entity.getPrenom() );
        agentDTO.dateNaissance( entity.getDateNaissance() );
        if ( entity.getSexe() != null ) {
            agentDTO.sexe( entity.getSexe().name() );
        }
        agentDTO.email( entity.getEmail() );
        agentDTO.telephone( entity.getTelephone() );
        agentDTO.photoProfil( entity.getPhotoProfil() );

        return agentDTO.build();
    }

    @Override
    public AgentEntity toEntity(AgentDTO dto) {
        if ( dto == null ) {
            return null;
        }

        AgentEntity.AgentEntityBuilder agentEntity = AgentEntity.builder();

        agentEntity.id( dto.getId() );
        agentEntity.matricule( dto.getMatricule() );
        agentEntity.nom( dto.getNom() );
        agentEntity.prenom( dto.getPrenom() );
        agentEntity.dateNaissance( dto.getDateNaissance() );
        if ( dto.getSexe() != null ) {
            agentEntity.sexe( Enum.valueOf( Sexe.class, dto.getSexe() ) );
        }
        agentEntity.email( dto.getEmail() );
        agentEntity.telephone( dto.getTelephone() );
        agentEntity.photoProfil( dto.getPhotoProfil() );

        return agentEntity.build();
    }

    @Override
    public List<AgentDTO> toDtoList(List<AgentEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<AgentDTO> list = new ArrayList<AgentDTO>( entities.size() );
        for ( AgentEntity agentEntity : entities ) {
            list.add( toDto( agentEntity ) );
        }

        return list;
    }
}
