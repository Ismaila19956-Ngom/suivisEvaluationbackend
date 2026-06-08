package com.evaluation.suivi.services;

import com.evaluation.suivi.entities.UserEntity;
import com.evaluation.suivi.mappers.UserMapper;
import com.evaluation.suivi.models.UserDTO;
import com.evaluation.suivi.repositories.UserRepository;
import com.evaluation.suivi.repositories.AgentRepository;
import com.evaluation.suivi.repositories.ProfileRepository;
import com.evaluation.suivi.models.UserCreationRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final AgentRepository agentRepository;
    private final ProfileRepository profileRepository;

    @Transactional(readOnly = true)
    public List<UserDTO> getAllUsers() {
        return userMapper.toDtoList(userRepository.findAll());
    }

    @Transactional(readOnly = true)
    public UserDTO getUserByLogin(String login) {
        UserEntity user = userRepository.findByLogin(login)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé avec le login : " + login));
        return userMapper.toDto(user);
    }

    public UserDTO createUser(UserCreationRequest request) {
        if (userRepository.findByLogin(request.getLogin()).isPresent()) {
            throw new RuntimeException("Un utilisateur existe déjà avec ce login");
        }
        UserEntity entity = new UserEntity();
        entity.setLogin(request.getLogin());
        entity.setPassword(passwordEncoder.encode(request.getPassword()));
        entity.setStatus(request.getStatus());
        entity.setFirstAttempt(true); // default logic
        
        if (request.getAgentId() != null) {
            entity.setAgent(agentRepository.findById(request.getAgentId())
                    .orElseThrow(() -> new RuntimeException("Agent non trouvé")));
        }
        
        if (request.getProfileId() != null) {
            entity.setProfile(profileRepository.findById(request.getProfileId())
                    .orElseThrow(() -> new RuntimeException("Profil non trouvé")));
        }
        
        UserEntity saved = userRepository.save(entity);
        return userMapper.toDto(saved);
    }

    public String generatePassword() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()_+";
        java.security.SecureRandom random = new java.security.SecureRandom();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 12; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }
}
