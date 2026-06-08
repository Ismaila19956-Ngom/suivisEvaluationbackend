package com.evaluation.suivi.mappers;

import com.evaluation.suivi.entities.EntrepreneurEntity;
import com.evaluation.suivi.models.EntrepreneurDTO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-07T00:21:45+0000",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8.0.8 (Alibaba)"
)
@Component
public class EntrepreneurMapperImpl implements EntrepreneurMapper {

    @Autowired
    private VisiteMapper visiteMapper;
    @Autowired
    private RemboursementMapper remboursementMapper;

    @Override
    public EntrepreneurDTO toDto(EntrepreneurEntity entity) {
        if ( entity == null ) {
            return null;
        }

        EntrepreneurDTO.EntrepreneurDTOBuilder entrepreneurDTO = EntrepreneurDTO.builder();

        entrepreneurDTO.id( entity.getId() );
        entrepreneurDTO.nom( entity.getNom() );
        entrepreneurDTO.prenom( entity.getPrenom() );
        entrepreneurDTO.departement( entity.getDepartement() );
        entrepreneurDTO.projet( entity.getProjet() );
        entrepreneurDTO.domaineActivite( entity.getDomaineActivite() );
        entrepreneurDTO.localisation( entity.getLocalisation() );
        entrepreneurDTO.sexe( entity.getSexe() );
        entrepreneurDTO.dateNaissance( entity.getDateNaissance() );
        entrepreneurDTO.telephone( entity.getTelephone() );
        entrepreneurDTO.cniPassport( entity.getCniPassport() );
        entrepreneurDTO.montantPret( entity.getMontantPret() );
        entrepreneurDTO.statutPaiement( entity.getStatutPaiement() );
        entrepreneurDTO.periodicite( entity.getPeriodicite() );
        entrepreneurDTO.dateEffetContrat( entity.getDateEffetContrat() );
        entrepreneurDTO.dateEcheanceContrat( entity.getDateEcheanceContrat() );
        entrepreneurDTO.visites( visiteMapper.toDtoList( entity.getVisites() ) );
        entrepreneurDTO.remboursements( remboursementMapper.toDtoList( entity.getRemboursements() ) );

        entrepreneurDTO.incubation( mapIncubation(entity) );

        return entrepreneurDTO.build();
    }

    @Override
    public EntrepreneurEntity toEntity(EntrepreneurDTO dto) {
        if ( dto == null ) {
            return null;
        }

        EntrepreneurEntity.EntrepreneurEntityBuilder entrepreneurEntity = EntrepreneurEntity.builder();

        entrepreneurEntity.id( dto.getId() );
        entrepreneurEntity.nom( dto.getNom() );
        entrepreneurEntity.prenom( dto.getPrenom() );
        entrepreneurEntity.departement( dto.getDepartement() );
        entrepreneurEntity.projet( dto.getProjet() );
        entrepreneurEntity.domaineActivite( dto.getDomaineActivite() );
        entrepreneurEntity.localisation( dto.getLocalisation() );
        entrepreneurEntity.sexe( dto.getSexe() );
        entrepreneurEntity.dateNaissance( dto.getDateNaissance() );
        entrepreneurEntity.telephone( dto.getTelephone() );
        entrepreneurEntity.cniPassport( dto.getCniPassport() );
        if ( dto.getMontantPret() != null ) {
            entrepreneurEntity.montantPret( dto.getMontantPret() );
        }
        if ( dto.getStatutPaiement() != null ) {
            entrepreneurEntity.statutPaiement( dto.getStatutPaiement() );
        }
        entrepreneurEntity.periodicite( dto.getPeriodicite() );
        entrepreneurEntity.dateEffetContrat( dto.getDateEffetContrat() );
        entrepreneurEntity.dateEcheanceContrat( dto.getDateEcheanceContrat() );

        entrepreneurEntity.incubationMentorat( dto.getIncubation() != null ? com.evaluation.suivi.entities.enums.EtatIncubation.fromValue(dto.getIncubation().getMentorat()) : null );
        entrepreneurEntity.incubationVisite( dto.getIncubation() != null ? com.evaluation.suivi.entities.enums.EtatIncubation.fromValue(dto.getIncubation().getVisiteEntreprise()) : null );

        return entrepreneurEntity.build();
    }

    @Override
    public List<EntrepreneurDTO> toDtoList(List<EntrepreneurEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<EntrepreneurDTO> list = new ArrayList<EntrepreneurDTO>( entities.size() );
        for ( EntrepreneurEntity entrepreneurEntity : entities ) {
            list.add( toDto( entrepreneurEntity ) );
        }

        return list;
    }
}
