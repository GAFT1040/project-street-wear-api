package com.academiadedesenvolvedores.project_street_wear.auth.dto;

import jakarta.validation.constraints.NotBlank;


public class LoginDTO {
    @NotBlank(message = "Email nao pode ser null")
    private String email;

    @NotBlank(message = "Senha nao pode ser nula")
    private String password;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
