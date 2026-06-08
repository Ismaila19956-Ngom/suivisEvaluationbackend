package com.evaluation.suivi.models;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDTO {
    private Long id;
    private String login;
    private Boolean status;
    private AgentDTO agent;
    private ProfileDTO profile;
}
