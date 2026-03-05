package com.app.talentflow.Services.Credential;

import com.app.talentflow.dtos.Credential.CredentialDto;
import com.app.talentflow.dtos.Credential.CredentialResponseDto;

import java.util.List;
import java.util.UUID;

public interface CredentialService {
    CredentialResponseDto createCredential(CredentialDto credentialDto);
    CredentialResponseDto updateCredential(UUID id, CredentialDto credentialDto);
    CredentialResponseDto getCredentialByEmail(String email);
    List<CredentialResponseDto> getAllCredentials();
    void deleteCredential(UUID id);
}
