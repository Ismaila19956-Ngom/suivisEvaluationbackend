package com.evaluation.suivi.security.jwt;

import com.evaluation.suivi.entities.UserEntity;
import com.evaluation.suivi.security.CustomUserDetails;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.security.Key;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Component
public class TokenProvider {

    private static final String AUTHORITIES_KEY = "auth";
    private static final String PROFILE_KEY = "profile";
    private static final String NAME_AGENT_KEY = "nameAgent";
    private static final String PROFILE_LIBELLE_KEY = "profileLibelle";
    private static final String USER_ID_KEY = "IdUser";

    private final String base64Secret;
    private final long tokenValidityInMilliseconds;
    private final long tokenValidityInMillisecondsForRememberMe;

    private Key key;
    private JwtParser jwtParser;

    public TokenProvider(
            @Value("${security-jwt.base64-secret}") String base64Secret,
            @Value("${security-jwt.token-validity-in-seconds}") long tokenValidityInSeconds,
            @Value("${security-jwt.token-validity-in-seconds-for-remember-me}") long tokenValidityInSecondsForRememberMe) {
        this.base64Secret = base64Secret;
        this.tokenValidityInMilliseconds = tokenValidityInSeconds * 1000;
        this.tokenValidityInMillisecondsForRememberMe = tokenValidityInSecondsForRememberMe * 1000;
    }

    @PostConstruct
    public void init() {
        byte[] keyBytes = Decoders.BASE64.decode(base64Secret);
        this.key = Keys.hmacShaKeyFor(keyBytes);
        this.jwtParser = Jwts.parserBuilder().setSigningKey(key).build();
    }

    public String createToken(Authentication authentication, boolean rememberMe) {
        // Collect authorities as list to be compatible with frontend checking array
        List<String> authoritiesList = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());

        String authoritiesString = String.join(",", authoritiesList);

        String nameAgent = "";
        String profileLibelle = "";
        String profileCode = "";
        Long userId = null;

        if (authentication.getPrincipal() instanceof CustomUserDetails) {
            CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
            UserEntity user = customUserDetails.getUserEntity();
            userId = user.getId();
            
            if (user.getAgent() != null) {
                String prenom = user.getAgent().getPrenom() != null ? user.getAgent().getPrenom() : "";
                String nom = user.getAgent().getNom() != null ? user.getAgent().getNom() : "";
                nameAgent = (prenom + " " + nom).trim();
            }

            if (user.getProfile() != null) {
                profileCode = user.getProfile().getCode() != null ? user.getProfile().getCode() : "";
                profileLibelle = user.getProfile().getLibelle() != null ? user.getProfile().getLibelle() : "";
            }
        }

        long now = (new Date()).getTime();
        Date validity;
        if (rememberMe) {
            validity = new Date(now + this.tokenValidityInMillisecondsForRememberMe);
        } else {
            validity = new Date(now + this.tokenValidityInMilliseconds);
        }

        return Jwts.builder()
                .setSubject(authentication.getName())
                // We add both: comma-separated string for backend validation and array for frontend permissions decoding
                .claim(AUTHORITIES_KEY, authoritiesList)
                .claim("auth_str", authoritiesString)
                .claim(PROFILE_KEY, profileCode)
                .claim(NAME_AGENT_KEY, nameAgent)
                .claim(PROFILE_LIBELLE_KEY, profileLibelle)
                .claim(USER_ID_KEY, userId)
                .signWith(key, SignatureAlgorithm.HS512)
                .setExpiration(validity)
                .compact();
    }

    public Authentication getAuthentication(String token) {
        Claims claims = jwtParser.parseClaimsJws(token).getBody();

        Object authClaim = claims.get(AUTHORITIES_KEY);
        Collection<? extends GrantedAuthority> authorities;

        if (authClaim instanceof Collection) {
            authorities = ((Collection<?>) authClaim).stream()
                    .map(obj -> new SimpleGrantedAuthority(obj.toString()))
                    .collect(Collectors.toList());
        } else {
            authorities = Arrays.stream(authClaim.toString().split(","))
                    .filter(auth -> !auth.trim().isEmpty())
                    .map(SimpleGrantedAuthority::new)
                    .collect(Collectors.toList());
        }

        User principal = new User(claims.getSubject(), "", authorities);

        return new UsernamePasswordAuthenticationToken(principal, token, authorities);
    }

    public boolean validateToken(String authToken) {
        try {
            jwtParser.parseClaimsJws(authToken);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            log.trace("Invalid JWT token.", e);
        }
        return false;
    }
}
