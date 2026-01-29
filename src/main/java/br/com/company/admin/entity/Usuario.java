package br.com.company.admin.entity;

import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table( name = "TBL_USUARIO")
public class Usuario  extends BaseAuditModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_USUARIO")
    @SequenceGenerator(sequenceName = "SEQ_USUARIO", allocationSize = 1, name = "SEQ_USUARIO")
    private Long id;

    @Column(length = 80)
    private String email;

    @Column(length = 80)
    private String nome;

    @Column(length = 14)
    private String cpfCnpj;

    @Column
    private String senha;

    @Column
    private String tokenRecuperacaoSenha;

    @Column
    private Boolean tokenRecuperacaoSenhaVerificado;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<UsuarioPerfil> usuarioPerfilLink;

    @Column(name = "bool_ativo")
    private Boolean ativo;

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    public Set<UsuarioPerfil> getUsuarioPerfilLink() {
        return usuarioPerfilLink;
    }

    public void setUsuarioPerfilLink(Set<UsuarioPerfil> usuarioPerfilLink) {
        this.usuarioPerfilLink = usuarioPerfilLink;
    }

    public Boolean getTokenRecuperacaoSenhaVerificado() {
        return tokenRecuperacaoSenhaVerificado;
    }

    public void setTokenRecuperacaoSenhaVerificado(Boolean tokenRecuperacaoSenhaVerificado) {
        this.tokenRecuperacaoSenhaVerificado = tokenRecuperacaoSenhaVerificado;
    }

    public String getTokenRecuperacaoSenha() {
        return tokenRecuperacaoSenha;
    }

    public void setTokenRecuperacaoSenha(String tokenRecuperacaoSenha) {
        this.tokenRecuperacaoSenha = tokenRecuperacaoSenha;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getCpfCnpj() {
        return cpfCnpj;
    }

    public void setCpfCnpj(String cpfCnpj) {
        this.cpfCnpj = cpfCnpj;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
