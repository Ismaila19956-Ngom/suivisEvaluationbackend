package com.evaluation.suivi.security;

import com.evaluation.suivi.security.rules.SecurityRule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;

@Component
public class AuditRule {
    private static final String API_PREFIX = "/audit";

    @Bean
    public SecurityRule getAuditRule() {
        return SecurityRule.builder()
                .httpMethod(HttpMethod.GET)
                .apiPattern(API_PREFIX + "/**")
                .apiPattern(API_PREFIX)
                .build()
                .condition()
                .hasPermission(SecurityPermissions.ALL_ACCESS)
                .end();
    }
}
