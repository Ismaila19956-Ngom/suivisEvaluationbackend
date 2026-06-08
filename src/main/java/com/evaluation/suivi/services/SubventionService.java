package com.evaluation.suivi.services;

import com.evaluation.suivi.entities.SecteurEntity;
import com.evaluation.suivi.entities.SubventionEntity;
import com.evaluation.suivi.mappers.SubventionMapper;
import com.evaluation.suivi.mappers.SecteurMapper;
import com.evaluation.suivi.models.SecteurDTO;
import com.evaluation.suivi.models.SubventionDTO;
import com.evaluation.suivi.repositories.SecteurRepository;
import com.evaluation.suivi.repositories.SubventionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class SubventionService {
    private final SubventionRepository subventionRepository;
    private final SecteurRepository secteurRepository;
    private final SubventionMapper subventionMapper;
    private final SecteurMapper secteurMapper;

    @Transactional(readOnly = true)
    public List<SubventionDTO> getAll() {
        return subventionMapper.toDtoList(subventionRepository.findAll());
    }

    @Transactional(readOnly = true)
    public Optional<SubventionDTO> getById(Long id) {
        return subventionRepository.findById(id).map(subventionMapper::toDto);
    }

    public SubventionDTO create(SubventionDTO dto) {
        SubventionEntity entity = subventionMapper.toEntity(dto);
        
        if (dto.getSecteursEligibles() != null && !dto.getSecteursEligibles().isEmpty()) {
            List<SecteurEntity> secteurs = secteurRepository.findAllById(dto.getSecteursEligibles());
            entity.setSecteursEligibles(new HashSet<>(secteurs));
        } else {
            entity.setSecteursEligibles(new HashSet<>());
        }

        SubventionEntity saved = subventionRepository.save(entity);
        return subventionMapper.toDto(saved);
    }

    public SubventionDTO update(Long id, SubventionDTO dto) {
        SubventionEntity entity = subventionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Subvention non trouvée avec l'id : " + id));

        entity.setAnnee(dto.getAnnee());
        entity.setBudgetGlobal(dto.getBudgetGlobal());
        entity.setStatut(dto.getStatut());

        if (dto.getSecteursEligibles() != null) {
            List<SecteurEntity> secteurs = secteurRepository.findAllById(dto.getSecteursEligibles());
            entity.setSecteursEligibles(new HashSet<>(secteurs));
        } else {
            entity.setSecteursEligibles(new HashSet<>());
        }

        SubventionEntity saved = subventionRepository.save(entity);
        return subventionMapper.toDto(saved);
    }

    public void delete(Long id) {
        subventionRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<SecteurDTO> getSecteursForAnnee(int annee) {
        return subventionRepository.findByAnnee(annee)
                .map(SubventionEntity::getSecteursEligibles)
                .map(secteurs -> secteurMapper.toDtoList(List.copyOf(secteurs)))
                .orElse(Collections.emptyList());
    }
}
