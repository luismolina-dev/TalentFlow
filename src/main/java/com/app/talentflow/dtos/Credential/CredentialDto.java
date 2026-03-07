package com.app.talentflow.dtos.Credential;

import com.app.talentflow.entities.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CredentialDto {

    @Email(message = "The email is not valid")
    private String email;

    @NotBlank(message = "The password can't be empty")
    private String password;

    @NotNull(message = "The role can't be empty")
    private Role role;
}
