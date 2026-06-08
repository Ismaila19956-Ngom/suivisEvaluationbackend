package com.evaluation.suivi.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserCreationRequest {
    private String login;
    private Boolean status;
    private Long agentId;
    private Long profileId;
    private String password;
    private String email;
}
