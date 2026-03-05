package com.app.talentflow.controllers;

import com.app.talentflow.Services.Credential.CredentialService;
import com.app.talentflow.dtos.Auth.AuthRequest;
import com.app.talentflow.dtos.Auth.AuthResponse;
import com.app.talentflow.dtos.Credential.CredentialResponseDto;
import com.app.talentflow.security.JwtToken;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtToken jwtToken;
    private final CredentialService credentialService;

    public AuthController(AuthenticationManager authenticationManager, JwtToken jwtToken, CredentialService credentialService) {
        this.authenticationManager = authenticationManager;
        this.jwtToken = jwtToken;
        this.credentialService = credentialService;
    }

    @PostMapping("/")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest authRequest) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getEmail(), authRequest.getPassword())
        );

        UserDetails userDetails = (UserDetails) auth.getPrincipal();
        assert userDetails != null;
        String token = jwtToken.generateToken(userDetails);
        CredentialResponseDto credentialResponseDto = credentialService.getCredentialByEmail(authRequest.getEmail());

        AuthResponse authResponse = new AuthResponse();
        authResponse.setToken(token);
        authResponse.setUser(credentialResponseDto);

        return ResponseEntity.ok(authResponse);
    }

}
