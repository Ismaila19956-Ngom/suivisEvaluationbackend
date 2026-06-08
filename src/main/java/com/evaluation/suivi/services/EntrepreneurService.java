package com.evaluation.suivi.services;

import com.evaluation.suivi.entities.EntrepreneurEntity;
import com.evaluation.suivi.entities.RemboursementEntity;
import com.evaluation.suivi.entities.VisiteEntity;
import com.evaluation.suivi.entities.enums.EtatIncubation;
import com.evaluation.suivi.mappers.EntrepreneurMapper;
import com.evaluation.suivi.mappers.RemboursementMapper;
import com.evaluation.suivi.mappers.VisiteMapper;
import com.evaluation.suivi.models.EntrepreneurDTO;
import com.evaluation.suivi.models.RemboursementDTO;
import com.evaluation.suivi.models.VisiteDTO;
import com.evaluation.suivi.repositories.EntrepreneurRepository;
import com.evaluation.suivi.repositories.RemboursementRepository;
import com.evaluation.suivi.repositories.VisiteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class EntrepreneurService {
    private final EntrepreneurRepository entrepreneurRepository;
    private final VisiteRepository visiteRepository;
    private final RemboursementRepository remboursementRepository;
    private final EntrepreneurMapper entrepreneurMapper;
    private final VisiteMapper visiteMapper;
    private final RemboursementMapper remboursementMapper;
    private final AuditService auditService;

    @Transactional(readOnly = true)
    public List<EntrepreneurDTO> getAll() {
        return entrepreneurMapper.toDtoList(entrepreneurRepository.findAll());
    }

    @Transactional(readOnly = true)
    public Optional<EntrepreneurDTO> getById(Long id) {
        return entrepreneurRepository.findById(id).map(entrepreneurMapper::toDto);
    }

    public EntrepreneurDTO add(EntrepreneurDTO dto) {
        EntrepreneurEntity entity = entrepreneurMapper.toEntity(dto);
        entity.setIncubationMentorat(EtatIncubation.A_VENIR);
        entity.setIncubationVisite(EtatIncubation.A_VENIR);
        entity.setVisites(new ArrayList<>());
        entity.setRemboursements(new ArrayList<>());
        EntrepreneurEntity saved = entrepreneurRepository.save(entity);
        auditService.logAction("CREATION", "Entrepreneurs", "Ajout de l'entrepreneur: " + saved.getPrenom() + " " + saved.getNom());
        return entrepreneurMapper.toDto(saved);
    }

    public EntrepreneurDTO update(Long id, EntrepreneurDTO dto) {
        EntrepreneurEntity entity = entrepreneurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entrepreneur non trouvé avec l'id : " + id));
        // Partial update — only update non-null scalar fields
        if (dto.getNom() != null) entity.setNom(dto.getNom());
        if (dto.getPrenom() != null) entity.setPrenom(dto.getPrenom());
        if (dto.getDepartement() != null) entity.setDepartement(dto.getDepartement());
        if (dto.getProjet() != null) entity.setProjet(dto.getProjet());
        if (dto.getDomaineActivite() != null) entity.setDomaineActivite(dto.getDomaineActivite());
        if (dto.getLocalisation() != null) entity.setLocalisation(dto.getLocalisation());
        if (dto.getTelephone() != null) entity.setTelephone(dto.getTelephone());
        if (dto.getMontantPret() != null) entity.setMontantPret(dto.getMontantPret());
        // Update incubation if provided
        if (dto.getIncubation() != null) {
            updateIncubation(id, dto.getIncubation());
        }
        EntrepreneurEntity saved = entrepreneurRepository.save(entity);
        auditService.logAction("MODIFICATION", "Entrepreneurs", "Mise à jour de l'entrepreneur: " + saved.getPrenom() + " " + saved.getNom());
        return entrepreneurMapper.toDto(saved);
    }

    public void delete(Long id) {
        EntrepreneurEntity entity = entrepreneurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entrepreneur non trouvé avec l'id : " + id));
        entrepreneurRepository.deleteById(id);
        auditService.logAction("SUPPRESSION", "Entrepreneurs", "Suppression de l'entrepreneur: " + entity.getPrenom() + " " + entity.getNom());
    }

    public void updateIncubation(Long entrepreneurId, EntrepreneurDTO.Incubation incubationDto) {
        EntrepreneurEntity entrepreneur = entrepreneurRepository.findById(entrepreneurId)
                .orElseThrow(() -> new RuntimeException("Entrepreneur non trouvé avec l'id : " + entrepreneurId));
        if (incubationDto.getMentorat() != null) {
            entrepreneur.setIncubationMentorat(EtatIncubation.fromValue(incubationDto.getMentorat()));
        }
        if (incubationDto.getVisiteEntreprise() != null) {
            entrepreneur.setIncubationVisite(EtatIncubation.fromValue(incubationDto.getVisiteEntreprise()));
        }
        entrepreneurRepository.save(entrepreneur);
    }

    // --- Visites ---
    @Transactional(readOnly = true)
    public List<VisiteDTO> getVisites(Long entrepreneurId) {
        return visiteMapper.toDtoList(visiteRepository.findByEntrepreneurId(entrepreneurId));
    }

    public VisiteDTO addVisite(Long entrepreneurId, VisiteDTO visiteDto) {
        EntrepreneurEntity entrepreneur = entrepreneurRepository.findById(entrepreneurId)
                .orElseThrow(() -> new RuntimeException("Entrepreneur non trouvé avec l'id : " + entrepreneurId));
        VisiteEntity visiteEntity = visiteMapper.toEntity(visiteDto);
        visiteEntity.setEntrepreneur(entrepreneur);
        return visiteMapper.toDto(visiteRepository.save(visiteEntity));
    }

    public VisiteDTO updateVisite(Long entrepreneurId, Long visiteId, VisiteDTO visiteDto) {
        VisiteEntity entity = visiteRepository.findById(visiteId)
                .orElseThrow(() -> new RuntimeException("Visite non trouvée avec l'id : " + visiteId));
        if (!entity.getEntrepreneur().getId().equals(entrepreneurId)) {
            throw new RuntimeException("La visite n'appartient pas à cet entrepreneur.");
        }
        visiteMapper.updateEntityFromDto(visiteDto, entity);
        return visiteMapper.toDto(visiteRepository.save(entity));
    }

    public void deleteVisite(Long entrepreneurId, Long visiteId) {
        visiteRepository.deleteById(visiteId);
    }

    // --- Remboursements ---
    @Transactional(readOnly = true)
    public List<RemboursementDTO> getRemboursements(Long entrepreneurId) {
        return remboursementMapper.toDtoList(remboursementRepository.findByEntrepreneurId(entrepreneurId));
    }

    public RemboursementDTO addRemboursement(Long entrepreneurId, RemboursementDTO remboursementDto) {
        EntrepreneurEntity entrepreneur = entrepreneurRepository.findById(entrepreneurId)
                .orElseThrow(() -> new RuntimeException("Entrepreneur non trouvé avec l'id : " + entrepreneurId));
        RemboursementEntity remboursementEntity = remboursementMapper.toEntity(remboursementDto);
        remboursementEntity.setEntrepreneur(entrepreneur);
        RemboursementEntity saved = remboursementRepository.save(remboursementEntity);

        // Recalculate statutPaiement
        List<RemboursementEntity> repayments = remboursementRepository.findByEntrepreneurId(entrepreneurId);
        double totalVerse = repayments.stream().mapToDouble(RemboursementEntity::getMontant).sum();
        int statutPaiement = (int) Math.min(100, Math.round((totalVerse / 500000.0) * 100));
        entrepreneur.setStatutPaiement(statutPaiement);
        entrepreneurRepository.save(entrepreneur);

        return remboursementMapper.toDto(saved);
    }

    public void deleteRemboursement(Long entrepreneurId, Long remboursementId) {
        RemboursementEntity entity = remboursementRepository.findById(remboursementId)
                .orElseThrow(() -> new RuntimeException("Remboursement non trouvé avec l'id : " + remboursementId));
        remboursementRepository.delete(entity);

        // Recalculate statutPaiement
        EntrepreneurEntity entrepreneur = entrepreneurRepository.findById(entrepreneurId)
                .orElseThrow(() -> new RuntimeException("Entrepreneur non trouvé avec l'id : " + entrepreneurId));
        List<RemboursementEntity> repayments = remboursementRepository.findByEntrepreneurId(entrepreneurId);
        double totalVerse = repayments.stream().mapToDouble(RemboursementEntity::getMontant).sum();
        int statutPaiement = (int) Math.min(100, Math.round((totalVerse / 500000.0) * 100));
        entrepreneur.setStatutPaiement(statutPaiement);
        entrepreneurRepository.save(entrepreneur);
    }
}
