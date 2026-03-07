package com.app.talentflow.controllers;

import com.app.talentflow.Services.Credential.CredentialService;
import com.app.talentflow.dtos.Credential.CredentialDto;
import com.app.talentflow.dtos.Credential.CredentialResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/credentials")
public class CredentialController {

    private final CredentialService credentialService;
    public CredentialController(CredentialService credentialService) {
        this.credentialService = credentialService;
    }

    @PostMapping("/")
    public ResponseEntity<CredentialResponseDto> createCredential(@Valid @RequestBody CredentialDto credentialDto) {
        return new ResponseEntity<>(credentialService.createCredential(credentialDto), HttpStatus.CREATED);
    }

    @PatchMapping("/{credentialId}")
    public ResponseEntity<CredentialResponseDto> updateCredential(@Valid @PathVariable UUID credentialId, @RequestBody CredentialDto credentialDto) {
        return ResponseEntity.ok(credentialService.updateCredential(credentialId, credentialDto));
    }

    @GetMapping("/")
    public ResponseEntity<List<CredentialResponseDto>> getAllCredentials() {
        return ResponseEntity.ok(credentialService.getAllCredentials());
    }

    @DeleteMapping("/{credentialId}")
    public ResponseEntity<Void> deleteCredential(@PathVariable UUID credentialId) {
        credentialService.deleteCredential(credentialId);
        return ResponseEntity.noContent().build();
    }
}
