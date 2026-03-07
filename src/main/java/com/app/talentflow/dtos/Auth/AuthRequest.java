package com.app.talentflow.dtos.Auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AuthRequest {

    @Email(message = "The email is not valid")
    private String email;

    @NotBlank(message = "The password can't be empty")
    private String password;
}
