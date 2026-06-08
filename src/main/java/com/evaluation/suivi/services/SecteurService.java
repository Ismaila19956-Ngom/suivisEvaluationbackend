package com.evaluation.suivi.services;

import com.evaluation.suivi.entities.SecteurEntity;
import com.evaluation.suivi.mappers.SecteurMapper;
import com.evaluation.suivi.models.SecteurDTO;
import com.evaluation.suivi.repositories.SecteurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SecteurService {
    private final SecteurRepository secteurRepository;
    private final SecteurMapper secteurMapper;
    private final AuditService auditService;

    @Transactional(readOnly = true)
    public List<SecteurDTO> getAll() {
        return secteurMapper.toDtoList(secteurRepository.findAll());
    }

    @Transactional(readOnly = true)
    public List<SecteurDTO> getActifs() {
        return secteurMapper.toDtoList(secteurRepository.findByActifTrue());
    }

    @Transactional(readOnly = true)
    public Optional<SecteurDTO> getById(Long id) {
        return secteurRepository.findById(id).map(secteurMapper::toDto);
    }

    @Transactional
    public SecteurDTO create(SecteurDTO dto) {
        if (secteurRepository.existsByNom(dto.getNom())) {
            throw new RuntimeException("Un secteur avec ce nom existe déjà");
        }
        SecteurEntity entity = secteurMapper.toEntity(dto);
        SecteurEntity saved = secteurRepository.save(entity);
        auditService.logAction("CREATION", "Secteurs", "Ajout du secteur: " + saved.getNom());
        return secteurMapper.toDto(saved);
    }

    @Transactional
    public SecteurDTO update(Long id, SecteurDTO dto) {
        SecteurEntity entity = secteurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Secteur non trouvé avec l'id: " + id));

        if (!entity.getNom().equals(dto.getNom()) && secteurRepository.existsByNom(dto.getNom())) {
            throw new RuntimeException("Un secteur avec ce nom existe déjà");
        }

        entity.setNom(dto.getNom());
        entity.setDescription(dto.getDescription());
        entity.setActif(dto.isActif());
        if (dto.getMontantPret() != null) {
            entity.setMontantPret(dto.getMontantPret());
        }

        SecteurEntity saved = secteurRepository.save(entity);
        auditService.logAction("MODIFICATION", "Secteurs", "Mise à jour du secteur: " + saved.getNom());
        return secteurMapper.toDto(saved);
    }

    @Transactional
    public void delete(Long id) {
        SecteurEntity entity = secteurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Secteur non trouvé avec l'id: " + id));
        secteurRepository.deleteById(id);
        auditService.logAction("SUPPRESSION", "Secteurs", "Suppression du secteur: " + entity.getNom());
    }
}
