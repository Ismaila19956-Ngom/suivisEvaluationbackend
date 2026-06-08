package com.evaluation.suivi.security.rules;

import com.evaluation.suivi.security.SecurityPermissions;
import lombok.Builder;
import lombok.Singular;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.access.expression.WebExpressionAuthorizationManager;
import org.springframework.util.StringUtils;

import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Builder
public class SecurityRule {

    private final HttpMethod httpMethod;

    @Singular
    private final List<String> apiPatterns;

    @Builder.Default
    private final boolean authenticated = true;

    @Builder.Default
    private final List<Condition> conditions = new ArrayList<>();

    public void configure(HttpSecurity httpSecurity) throws Exception {
        String authenticationAccess = authenticated ? "isAuthenticated()" : null;

        String allConditions = conditions.stream()
                .map(Condition::toFormat)
                .filter(s -> s != null && !s.isEmpty())
                .collect(() -> new StringJoiner(" or ", "(", ")").setEmptyValue(""), StringJoiner::add, StringJoiner::merge)
                .toString();

        String access = Arrays.stream(new String[]{authenticationAccess, allConditions})
                .filter(s -> s != null && !s.isEmpty())
                .collect(() -> new StringJoiner(" and ", "(", ")").setEmptyValue(""), StringJoiner::add, StringJoiner::merge)
                .toString();

        if (access.isEmpty()) {
            log.trace("Configuring access for URIs {} \"{}\" with no condition", httpMethod, apiPatterns);
            httpSecurity.authorizeHttpRequests(authz -> 
                authz.requestMatchers(httpMethod, apiPatterns.toArray(new String[]{})).permitAll()
            );
        } else {
            log.trace("Configuring access for URIs {} \"{}\" with condition: {}", httpMethod, apiPatterns, access);
            httpSecurity.authorizeHttpRequests(authz -> 
                authz.requestMatchers(httpMethod, apiPatterns.toArray(new String[]{}))
                     .access(new WebExpressionAuthorizationManager(access))
            );
        }
    }

    public Condition condition() {
        Condition condition = new Condition(this);
        this.conditions.add(condition);
        return condition;
    }

    public static class Condition {
        private final Set<SecurityPermissions> permissions = new HashSet<>();
        private String controlMethod;
        private final SecurityRule securityRule;

        public Condition(SecurityRule securityRule) {
            this.securityRule = securityRule;
        }

        public Condition hasPermission(SecurityPermissions permission) {
            this.permissions.add(permission);
            return this;
        }

        public Condition controlMethod(String controlMethod) {
            this.controlMethod = controlMethod;
            return this;
        }

        public Condition or() {
            return securityRule.condition();
        }

        public SecurityRule end() {
            return securityRule;
        }

        private String toFormat() {
            StringJoiner result = new StringJoiner(" and ", "(", ")").setEmptyValue("");
            if (!this.permissions.isEmpty()) {
                String anyAuthorities = this.permissions.stream()
                        .map(r -> "'" + r.name() + "'")
                        .collect(Collectors.joining(","));
                result.add("hasAnyAuthority(" + anyAuthorities + ")");
            }
            if (StringUtils.hasText(controlMethod)) {
                result.add(controlMethod);
            }
            return result.toString();
        }
    }
}
