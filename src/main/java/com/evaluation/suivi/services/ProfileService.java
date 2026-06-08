package com.evaluation.suivi.services;

import com.evaluation.suivi.entities.ProfileEntity;
import com.evaluation.suivi.entities.enums.Portee;
import com.evaluation.suivi.mappers.ProfileMapper;
import com.evaluation.suivi.models.ProfileDTO;
import com.evaluation.suivi.repositories.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ProfileService {

    private final ProfileRepository profileRepository;
    private final ProfileMapper profileMapper;

    @Transactional(readOnly = true)
    public List<ProfileDTO> getAll() {
        return profileMapper.toDtoList(profileRepository.findAll());
    }

    @Transactional(readOnly = true)
    public Optional<ProfileDTO> getById(Long id) {
        return profileRepository.findById(id).map(profileMapper::toDto);
    }

    public ProfileDTO create(ProfileDTO dto) {
        ProfileEntity entity = new ProfileEntity();
        entity.setCode(dto.getCode());
        entity.setLibelle(dto.getLibelle());
        if (dto.getPortee() != null) {
            entity.setPortee(Portee.valueOf(dto.getPortee()));
        }
        entity.setPermissions(dto.getPermissions());
        ProfileEntity saved = profileRepository.save(entity);
        return profileMapper.toDto(saved);
    }

    public ProfileDTO update(Long id, ProfileDTO dto) {
        ProfileEntity entity = profileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profil non trouvé avec l'id : " + id));
        entity.setCode(dto.getCode());
        entity.setLibelle(dto.getLibelle());
        if (dto.getPortee() != null) {
            entity.setPortee(Portee.valueOf(dto.getPortee()));
        }
        if (entity.getPermissions() != null) {
            entity.getPermissions().clear();
            if (dto.getPermissions() != null) {
                entity.getPermissions().addAll(dto.getPermissions());
            }
        } else {
            entity.setPermissions(dto.getPermissions());
        }
        return profileMapper.toDto(profileRepository.save(entity));
    }

    public void delete(Long id) {
        profileRepository.deleteById(id);
    }
}
