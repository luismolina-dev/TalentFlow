package com.app.talentflow.Services.Credential;

import com.app.talentflow.Repositories.CredentialRepository;
import com.app.talentflow.dtos.Credential.CredentialDto;
import com.app.talentflow.dtos.Credential.CredentialResponseDto;
import com.app.talentflow.entities.Credential;
import com.app.talentflow.mappers.CredentialMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public class CredentialServiceImpl implements CredentialService {

    private final CredentialRepository credentialRepository;
    private final CredentialMapper credentialMapper;
    private final PasswordEncoder passwordEncoder;

    public CredentialServiceImpl(CredentialRepository credentialRepository, CredentialMapper credentialMapper, PasswordEncoder passwordEncoder) {
        this.credentialRepository = credentialRepository;
        this.credentialMapper = credentialMapper;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public CredentialResponseDto createCredential(CredentialDto credentialDto) {

        if (credentialRepository.existsByEmail(credentialDto.getEmail())){
            throw new RuntimeException("Email already exists");
        }

        Credential credential = credentialMapper.toEntity(credentialDto);

        credential.setPassword(passwordEncoder.encode(credentialDto.getPassword()));

        credentialRepository.save(credential);

        return credentialMapper.toResponseDto(credential);
    }

    @Override
    public CredentialResponseDto updateCredential(UUID id, CredentialDto credentialDto) {

        Credential credential = credentialRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        credentialMapper.updateCredentialFromDto(credentialDto, credential);

        credentialRepository.save(credential);

        return credentialMapper.toResponseDto(credential);
    }

    @Override
    public CredentialResponseDto getCredentialByEmail(String email) {
        Credential credential = credentialRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return credentialMapper.toResponseDto(credential);
    }

    @Override
    public List<CredentialResponseDto> getAllCredentials() {
        return credentialRepository.findAll().stream().map(credentialMapper::toResponseDto).toList();
    }

    @Override
    public void deleteCredential(UUID id) {
        if (!credentialRepository.existsById(id)){
            throw new RuntimeException("User not found");
        }

        credentialRepository.deleteById(id);
    }
}
