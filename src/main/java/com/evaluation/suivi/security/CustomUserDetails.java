package com.evaluation.suivi.security;

import com.evaluation.suivi.entities.UserEntity;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;

@Getter
public class CustomUserDetails extends User {
    private static final long serialVersionUID = 1L;
    
    private final Long userId;
    private final UserEntity userEntity;

    public CustomUserDetails(String username, String password, Collection<? extends GrantedAuthority> authorities, Long userId, UserEntity userEntity) {
        super(username, password, authorities);
        this.userId = userId;
        this.userEntity = userEntity;
    }
}
