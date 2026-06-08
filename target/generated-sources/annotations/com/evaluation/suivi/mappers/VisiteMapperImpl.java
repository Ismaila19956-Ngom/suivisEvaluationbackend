package com.evaluation.suivi.mappers;

import com.evaluation.suivi.entities.VisiteEntity;
import com.evaluation.suivi.models.VisiteDTO;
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
public class VisiteMapperImpl implements VisiteMapper {

    @Override
    public VisiteDTO toDto(VisiteEntity entity) {
        if ( entity == null ) {
            return null;
        }

        VisiteDTO.VisiteDTOBuilder visiteDTO = VisiteDTO.builder();

        visiteDTO.id( entity.getId() );
        visiteDTO.date( entity.getDate() );
        visiteDTO.animateur( entity.getAnimateur() );
        visiteDTO.lieu( entity.getLieu() );
        visiteDTO.objet( entity.getObjet() );
        visiteDTO.objetAutre( entity.getObjetAutre() );
        visiteDTO.activitesPrevues( entity.getActivitesPrevues() );
        visiteDTO.activitesRealisees( entity.getActivitesRealisees() );
        visiteDTO.niveauAvancement( entity.getNiveauAvancement() );
        visiteDTO.constatsTechniques( entity.getConstatsTechniques() );
        visiteDTO.montantTotal( entity.getMontantTotal() );
        visiteDTO.montantUtilise( entity.getMontantUtilise() );
        visiteDTO.utilisationConforme( entity.getUtilisationConforme() );
        visiteDTO.piecesJustificatives( entity.getPiecesJustificatives() );
        visiteDTO.situationRemboursement( entity.getSituationRemboursement() );
        visiteDTO.difficultesTechniques( entity.isDifficultesTechniques() );
        visiteDTO.difficultesFinancieres( entity.isDifficultesFinancieres() );
        visiteDTO.difficultesOrganisationnelles( entity.isDifficultesOrganisationnelles() );
        visiteDTO.difficultesAutres( entity.isDifficultesAutres() );
        visiteDTO.descriptionDifficultes( entity.getDescriptionDifficultes() );
        visiteDTO.mesuresCorrectives( entity.getMesuresCorrectives() );
        visiteDTO.recommandations( entity.getRecommandations() );
        visiteDTO.appreciationGenerale( entity.getAppreciationGenerale() );
        visiteDTO.observations( entity.getObservations() );
        visiteDTO.engagementBeneficiaire( entity.getEngagementBeneficiaire() );

        return visiteDTO.build();
    }

    @Override
    public VisiteEntity toEntity(VisiteDTO dto) {
        if ( dto == null ) {
            return null;
        }

        VisiteEntity.VisiteEntityBuilder visiteEntity = VisiteEntity.builder();

        visiteEntity.id( dto.getId() );
        visiteEntity.date( dto.getDate() );
        visiteEntity.animateur( dto.getAnimateur() );
        visiteEntity.lieu( dto.getLieu() );
        visiteEntity.objet( dto.getObjet() );
        visiteEntity.objetAutre( dto.getObjetAutre() );
        visiteEntity.activitesPrevues( dto.getActivitesPrevues() );
        visiteEntity.activitesRealisees( dto.getActivitesRealisees() );
        visiteEntity.niveauAvancement( dto.getNiveauAvancement() );
        visiteEntity.constatsTechniques( dto.getConstatsTechniques() );
        visiteEntity.montantTotal( dto.getMontantTotal() );
        visiteEntity.montantUtilise( dto.getMontantUtilise() );
        visiteEntity.utilisationConforme( dto.getUtilisationConforme() );
        visiteEntity.piecesJustificatives( dto.getPiecesJustificatives() );
        visiteEntity.situationRemboursement( dto.getSituationRemboursement() );
        visiteEntity.difficultesTechniques( dto.isDifficultesTechniques() );
        visiteEntity.difficultesFinancieres( dto.isDifficultesFinancieres() );
        visiteEntity.difficultesOrganisationnelles( dto.isDifficultesOrganisationnelles() );
        visiteEntity.difficultesAutres( dto.isDifficultesAutres() );
        visiteEntity.descriptionDifficultes( dto.getDescriptionDifficultes() );
        visiteEntity.mesuresCorrectives( dto.getMesuresCorrectives() );
        visiteEntity.recommandations( dto.getRecommandations() );
        visiteEntity.appreciationGenerale( dto.getAppreciationGenerale() );
        visiteEntity.observations( dto.getObservations() );
        visiteEntity.engagementBeneficiaire( dto.getEngagementBeneficiaire() );

        return visiteEntity.build();
    }

    @Override
    public List<VisiteDTO> toDtoList(List<VisiteEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<VisiteDTO> list = new ArrayList<VisiteDTO>( entities.size() );
        for ( VisiteEntity visiteEntity : entities ) {
            list.add( toDto( visiteEntity ) );
        }

        return list;
    }

    @Override
    public void updateEntityFromDto(VisiteDTO dto, VisiteEntity entity) {
        if ( dto == null ) {
            return;
        }

        entity.setId( dto.getId() );
        entity.setDate( dto.getDate() );
        entity.setAnimateur( dto.getAnimateur() );
        entity.setLieu( dto.getLieu() );
        entity.setObjet( dto.getObjet() );
        entity.setObjetAutre( dto.getObjetAutre() );
        entity.setActivitesPrevues( dto.getActivitesPrevues() );
        entity.setActivitesRealisees( dto.getActivitesRealisees() );
        entity.setNiveauAvancement( dto.getNiveauAvancement() );
        entity.setConstatsTechniques( dto.getConstatsTechniques() );
        entity.setMontantTotal( dto.getMontantTotal() );
        entity.setMontantUtilise( dto.getMontantUtilise() );
        entity.setUtilisationConforme( dto.getUtilisationConforme() );
        entity.setPiecesJustificatives( dto.getPiecesJustificatives() );
        entity.setSituationRemboursement( dto.getSituationRemboursement() );
        entity.setDifficultesTechniques( dto.isDifficultesTechniques() );
        entity.setDifficultesFinancieres( dto.isDifficultesFinancieres() );
        entity.setDifficultesOrganisationnelles( dto.isDifficultesOrganisationnelles() );
        entity.setDifficultesAutres( dto.isDifficultesAutres() );
        entity.setDescriptionDifficultes( dto.getDescriptionDifficultes() );
        entity.setMesuresCorrectives( dto.getMesuresCorrectives() );
        entity.setRecommandations( dto.getRecommandations() );
        entity.setAppreciationGenerale( dto.getAppreciationGenerale() );
        entity.setObservations( dto.getObservations() );
        entity.setEngagementBeneficiaire( dto.getEngagementBeneficiaire() );
    }
}
