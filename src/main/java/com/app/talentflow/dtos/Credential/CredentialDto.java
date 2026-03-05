package com.app.talentflow.dtos.Credential;

import com.app.talentflow.entities.Role;
import lombok.Data;

@Data
public class CredentialDto {
    private String email;
    private String password;
    private Role role;
}
