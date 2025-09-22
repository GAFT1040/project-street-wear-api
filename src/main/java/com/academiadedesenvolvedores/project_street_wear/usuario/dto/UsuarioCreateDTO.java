package com.academiadedesenvolvedores.project_street_wear.usuario.dto;

import com.academiadedesenvolvedores.project_street_wear.enums.Role;
import com.academiadedesenvolvedores.project_street_wear.validation.ValidRole;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class UsuarioCreateDTO {
    @NotBlank(message = "O 'nome' é de preenchimento obrigatório.")
    @Size(min = 3, max = 120, message = "O nome deve ter entre 3 e 120 caractéres!")
    @Schema(description = "Nome do usuário", example = "Gabriel")
    private String name;

    @NotBlank(message = "O 'email' é de preenchimento obrigatório.")
    @Email (message = "O email é inválido!")
    @Schema(description = "Email do usuário", example = "gabriel@gmail.com")
    private String email;

    @NotBlank(message = "A 'senha' é de preenchimento obrigatório.")
    @Size(min = 8, message = "A senha deve ter no mínimo 8 caractéres!")
    @Schema(description = "Senha do usuário", example = "Gato_256")
    private String password;

    @NotNull(message = "O 'role' é de preenchimento obrigatório.")
    @ValidRole(message = "A 'role' é inválida.")
    @Schema(description = "Tipo do usuário", example = "ADMIN")
    private Role role;

    public String getName() {
        return name;
    }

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

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}


