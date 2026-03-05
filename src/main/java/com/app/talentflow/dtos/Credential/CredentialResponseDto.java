package com.app.talentflow.dtos.Credential;

import com.app.talentflow.entities.Role;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

import java.util.UUID;

@Data
@JsonPropertyOrder({"id", "email", "role"})
public class CredentialResponseDto {
    private UUID id;
    private String email;
    private Role role;
}
