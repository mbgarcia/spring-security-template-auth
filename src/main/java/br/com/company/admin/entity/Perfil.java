package br.com.company.admin.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table( name = "TBL_PERFIL")
public class Perfil  extends BaseAuditModel {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_PERFIL")
    @SequenceGenerator(sequenceName = "SEQ_PERFIL", allocationSize = 1, name = "SEQ_PERFIL")
    private Long id;

    @Column(length = 50)
    private String nome;

    private Boolean admin;

    @OneToMany(mappedBy = "perfil", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Set<Permissao> permissoes = new HashSet<>();

    @OneToMany(mappedBy = "perfil", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<UsuarioPerfil> usuarioPerfilLink = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Boolean getAdmin() {
        return admin;
    }

    public void setAdmin(Boolean admin) {
        this.admin = admin;
    }

    public Set<Permissao> getPermissoes() {
        return permissoes;
    }

    public void setPermissoes(Set<Permissao> permissoes) {
        this.permissoes = permissoes;
    }

    public Set<UsuarioPerfil> getUsuarioPerfilLink() {
        return usuarioPerfilLink;
    }

    public void setUsuarioPerfilLink(Set<UsuarioPerfil> usuarioPerfilLink) {
        this.usuarioPerfilLink = usuarioPerfilLink;
    }
}
