package com.evaluation.suivi.services;

import com.evaluation.suivi.entities.ParametreEntity;
import com.evaluation.suivi.mappers.ParametreMapper;
import com.evaluation.suivi.models.ParametreDTO;
import com.evaluation.suivi.repositories.ParametreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ParametreService {
    private final ParametreRepository parametreRepository;
    private final ParametreMapper parametreMapper;
    private final AuditService auditService;

    @Transactional(readOnly = true)
    public List<ParametreDTO> getAll() {
        return parametreMapper.toDtoList(parametreRepository.findAll());
    }

    @Transactional(readOnly = true)
    public List<ParametreDTO> getByType(String type) {
        return parametreMapper.toDtoList(parametreRepository.findByTypeOrderByLibelleAsc(type));
    }

    @Transactional(readOnly = true)
    public List<ParametreDTO> getActifsByType(String type) {
        return parametreMapper.toDtoList(parametreRepository.findByTypeAndActifTrueOrderByLibelleAsc(type));
    }

    @Transactional(readOnly = true)
    public Optional<ParametreDTO> getById(Long id) {
        return parametreRepository.findById(id).map(parametreMapper::toDto);
    }

    public ParametreDTO create(ParametreDTO dto) {
        if (parametreRepository.findByTypeAndCode(dto.getType(), dto.getCode()).isPresent()) {
            throw new RuntimeException("Un paramètre de ce type avec ce code existe déjà.");
        }
        ParametreEntity entity = parametreMapper.toEntity(dto);
        
        if (dto.getParentId() != null) {
            ParametreEntity parent = parametreRepository.findById(dto.getParentId())
                .orElseThrow(() -> new RuntimeException("Parent non trouvé"));
            entity.setParent(parent);
        } else {
            entity.setParent(null);
        }

        ParametreEntity saved = parametreRepository.save(entity);
        
        auditService.logAction("CREATION", "Paramètres", "Ajout du paramètre " + saved.getType() + " : " + saved.getCode());
        
        return parametreMapper.toDto(saved);
    }

    public ParametreDTO update(Long id, ParametreDTO dto) {
        ParametreEntity existing = parametreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paramètre introuvable avec l'ID: " + id));

        existing.setLibelle(dto.getLibelle());
        existing.setActif(dto.isActif());
        
        if (dto.getParentId() != null) {
            ParametreEntity parent = parametreRepository.findById(dto.getParentId())
                .orElseThrow(() -> new RuntimeException("Parent non trouvé"));
            existing.setParent(parent);
        } else {
            existing.setParent(null);
        }

        ParametreEntity saved = parametreRepository.save(existing);
        
        auditService.logAction("MODIFICATION", "Paramètres", "Mise à jour du paramètre " + saved.getType() + " : " + saved.getCode());
        
        return parametreMapper.toDto(saved);
    }

    public void delete(Long id) {
        ParametreEntity existing = parametreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paramètre introuvable avec l'ID: " + id));
        
        parametreRepository.deleteById(id);
        
        auditService.logAction("SUPPRESSION", "Paramètres", "Suppression du paramètre " + existing.getType() + " : " + existing.getCode());
    }
}
