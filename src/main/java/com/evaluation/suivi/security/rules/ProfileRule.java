package com.evaluation.suivi.security.rules;

import com.evaluation.suivi.security.SecurityPermissions;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;

@Component
public class ProfileRule {

    private static final String API_PREFIX = "/profils";

    @Bean
    public SecurityRule getProfilesRule() {
        return SecurityRule.builder()
                .httpMethod(HttpMethod.GET)
                .apiPattern(API_PREFIX)
                .apiPattern(API_PREFIX + "/*")
                .build()
                .condition()
                .hasPermission(SecurityPermissions.ALL_ACCESS)
                .or()
                .hasPermission(SecurityPermissions.READ_PROFILE)
                .end();
    }

    @Bean
    public SecurityRule createProfileRule() {
        return SecurityRule.builder()
                .httpMethod(HttpMethod.POST)
                .apiPattern(API_PREFIX)
                .build()
                .condition()
                .hasPermission(SecurityPermissions.ALL_ACCESS)
                .end();
    }

    @Bean
    public SecurityRule updateProfileRule() {
        return SecurityRule.builder()
                .httpMethod(HttpMethod.PUT)
                .apiPattern(API_PREFIX + "/*")
                .build()
                .condition()
                .hasPermission(SecurityPermissions.ALL_ACCESS)
                .or()
                .hasPermission(SecurityPermissions.READ_PROFILE)
                .end();
    }

    @Bean
    public SecurityRule deleteProfileRule() {
        return SecurityRule.builder()
                .httpMethod(HttpMethod.DELETE)
                .apiPattern(API_PREFIX + "/*")
                .build()
                .condition()
                .hasPermission(SecurityPermissions.ALL_ACCESS)
                .end();
    }
}
