package com.app.talentflow.dtos.Auth;

import com.app.talentflow.dtos.Credential.CredentialResponseDto;
import lombok.Data;

@Data
public class AuthResponse {
    private String token;
    private CredentialResponseDto user;
}
