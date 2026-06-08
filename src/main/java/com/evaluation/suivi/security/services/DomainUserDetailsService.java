package com.evaluation.suivi.security.services;

import com.evaluation.suivi.entities.UserEntity;
import com.evaluation.suivi.repositories.UserRepository;
import com.evaluation.suivi.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Collections;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class DomainUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity user = userRepository.findByLogin(username)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé avec le login : " + username));

        if (user.getStatus() != null && !user.getStatus()) {
            throw new RuntimeException("L'utilisateur " + username + " est désactivé");
        }

        Collection<GrantedAuthority> authorities = Collections.emptyList();
        if (user.getProfile() != null && user.getProfile().getPermissions() != null) {
            authorities = user.getProfile().getPermissions().stream()
                    .map(SimpleGrantedAuthority::new)
                    .collect(Collectors.toList());
        }

        return new CustomUserDetails(
                user.getLogin(),
                user.getPassword(),
                authorities,
                user.getId(),
                user
        );
    }
}
