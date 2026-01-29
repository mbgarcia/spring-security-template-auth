package br.com.company.admin.entity;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table( name = "TBL_PERMISSAO")
public class Permissao {

    @EmbeddedId
    private PermissaoPK id;

    @ManyToOne
    @MapsId("perfilId")
    @JoinColumn(name = "IDPERFIL", nullable = false)
    private Perfil perfil;

    @ManyToOne
    @MapsId("recursoId")
    @JoinColumn(name = "IDRECURSO", nullable = false)
    private Recurso recurso;

    @Column
    private Boolean ativo;

    public Permissao() {
    }

    public PermissaoPK getId() {
        return id;
    }

    public void setId(PermissaoPK id) {
        this.id = id;
    }

    public Perfil getPerfil() {
        return perfil;
    }

    public void setPerfil(Perfil perfil) {
        this.perfil = perfil;
    }

    public Recurso getRecurso() {
        return recurso;
    }

    public void setRecurso(Recurso recurso) {
        this.recurso = recurso;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Permissao permissao = (Permissao) o;
        return Objects.equals(id, permissao.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
