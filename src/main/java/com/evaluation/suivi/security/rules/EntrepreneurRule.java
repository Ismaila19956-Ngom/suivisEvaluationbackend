package com.evaluation.suivi.security.rules;

import com.evaluation.suivi.security.SecurityPermissions;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;

@Component
public class EntrepreneurRule {

    private static final String API_PREFIX = "/entrepreneurs";

    @Bean
    public SecurityRule getEntrepreneursRule() {
        return SecurityRule.builder()
                .httpMethod(HttpMethod.GET)
                .apiPattern(API_PREFIX)
                .apiPattern(API_PREFIX + "/*")
                .build()
                .condition()
                .hasPermission(SecurityPermissions.ALL_ACCESS)
                .hasPermission(SecurityPermissions.READ_ENTREPRENEUR)
                .end();
    }

    @Bean
    public SecurityRule createEntrepreneurRule() {
        return SecurityRule.builder()
                .httpMethod(HttpMethod.POST)
                .apiPattern(API_PREFIX)
                .apiPattern(API_PREFIX + "/*/visites")
                .apiPattern(API_PREFIX + "/*/remboursements")
                .build()
                .condition()
                .hasPermission(SecurityPermissions.ALL_ACCESS)
                .hasPermission(SecurityPermissions.CREATE_ENTREPRENEUR)
                .end();
    }

    @Bean
    public SecurityRule updateEntrepreneurRule() {
        return SecurityRule.builder()
                .httpMethod(HttpMethod.PUT)
                .apiPattern(API_PREFIX + "/*")
                .apiPattern(API_PREFIX + "/*/incubation")
                .build()
                .condition()
                .hasPermission(SecurityPermissions.ALL_ACCESS)
                .hasPermission(SecurityPermissions.UPDATE_ENTREPRENEUR)
                .end();
    }
    
    @Bean
    public SecurityRule deleteEntrepreneurRule() {
        return SecurityRule.builder()
                .httpMethod(HttpMethod.DELETE)
                .apiPattern(API_PREFIX + "/*")
                .apiPattern(API_PREFIX + "/*/visites/*")
                .apiPattern(API_PREFIX + "/*/remboursements/*")
                .build()
                .condition()
                .hasPermission(SecurityPermissions.ALL_ACCESS)
                .hasPermission(SecurityPermissions.DELETE_ENTREPRENEUR)
                .end();
    }
}
