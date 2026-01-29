package br.com.company.admin.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UsuarioAutenticacaoRequestDTO {

    @NotBlank(message = "Email obrigatório")
    @Size(max = 60)
    @Email(message = "Email inválido")
    private String email;


    @NotBlank(message = "Senha obrigatória")
    @Size(max = 60)
    private String senha;

    public String getEmail() {
        return email;
    }

    public String getSenha() {
        return senha;
    }
}
