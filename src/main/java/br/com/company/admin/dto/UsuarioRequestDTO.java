package br.com.company.admin.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.br.CPF;

public class UsuarioRequestDTO {
    @NotBlank(message = "Email do usuário obrigatório")
    @Size(max = 60)
    @Email(message = "Email inválido")
    private String email;

    @NotBlank(message = "Nome do usuário obrigatório")
    @Size(max = 50)
    private String nome;

    @NotBlank(message = "Identificação do usuário obrigatória")
    @Size(min = 11, max = 14, message = "Identificação precisa ter exatamente {max} caracteres: '${validatedValue}'")
    @CPF(message = "CPF inválido")
    private String cpfCnpj;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpfCnpj() {
        return cpfCnpj;
    }

    public void setCpfCnpj(String cpfCnpj) {
        this.cpfCnpj = cpfCnpj;
    }
}
