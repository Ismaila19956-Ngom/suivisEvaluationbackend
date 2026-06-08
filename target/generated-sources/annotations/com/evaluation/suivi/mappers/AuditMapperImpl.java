package com.evaluation.suivi.mappers;

import com.evaluation.suivi.entities.AuditEntity;
import com.evaluation.suivi.models.AuditDTO;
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
public class AuditMapperImpl implements AuditMapper {

    @Override
    public AuditDTO toDto(AuditEntity entity) {
        if ( entity == null ) {
            return null;
        }

        AuditDTO.AuditDTOBuilder auditDTO = AuditDTO.builder();

        auditDTO.id( entity.getId() );
        auditDTO.dateAction( entity.getDateAction() );
        auditDTO.username( entity.getUsername() );
        auditDTO.action( entity.getAction() );
        auditDTO.module( entity.getModule() );
        auditDTO.details( entity.getDetails() );
        auditDTO.ipAddress( entity.getIpAddress() );

        return auditDTO.build();
    }

    @Override
    public AuditEntity toEntity(AuditDTO dto) {
        if ( dto == null ) {
            return null;
        }

        AuditEntity.AuditEntityBuilder auditEntity = AuditEntity.builder();

        auditEntity.id( dto.getId() );
        auditEntity.dateAction( dto.getDateAction() );
        auditEntity.username( dto.getUsername() );
        auditEntity.action( dto.getAction() );
        auditEntity.module( dto.getModule() );
        auditEntity.details( dto.getDetails() );
        auditEntity.ipAddress( dto.getIpAddress() );

        return auditEntity.build();
    }

    @Override
    public List<AuditDTO> toDtoList(List<AuditEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<AuditDTO> list = new ArrayList<AuditDTO>( entities.size() );
        for ( AuditEntity auditEntity : entities ) {
            list.add( toDto( auditEntity ) );
        }

        return list;
    }
}
