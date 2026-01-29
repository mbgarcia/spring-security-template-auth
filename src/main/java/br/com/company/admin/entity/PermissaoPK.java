package br.com.company.admin.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class PermissaoPK implements Serializable {

    @Column(name = "IDRECURSO")
    private Long recursoId;

    @Column(name = "IDPERFIL")
    private Long perfilId;

    public Long getRecursoId() {
        return recursoId;
    }

    public void setRecursoId(Long recursoId) {
        this.recursoId = recursoId;
    }

    public Long getPerfilId() {
        return perfilId;
    }

    public void setPerfilId(Long perfilId) {
        this.perfilId = perfilId;
    }

    public PermissaoPK() {
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PermissaoPK that = (PermissaoPK) o;
        return Objects.equals(recursoId, that.recursoId) && Objects.equals(perfilId, that.perfilId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(recursoId, perfilId);
    }
}
