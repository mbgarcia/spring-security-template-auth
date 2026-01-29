package br.com.company.admin.entity;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "TBL_USUARIO_PERFIL")
@IdClass(UsuarioPerfilPK.class)
public class UsuarioPerfil extends BaseAuditModel {
	
	@ManyToOne
	@Id
    @JoinColumn(name = "IDUSUARIO", referencedColumnName = "id")
    private Usuario usuario;

    @ManyToOne
	@Id
    @JoinColumn(name = "IDPERFIL", referencedColumnName = "id")
    private Perfil perfil;
    
    @Column
    private Boolean ativo;

    public UsuarioPerfil() {
    }
    
	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public Perfil getPerfil() {
		return perfil;
	}

	public void setPerfil(Perfil perfil) {
		this.perfil = perfil;
	}

	@Override
	public int hashCode() {
		return Objects.hash(perfil.getId(), usuario.getId());
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		UsuarioPerfil other = (UsuarioPerfil) obj;
		return Objects.equals(perfil.getId(), other.perfil.getId()) && Objects.equals(usuario.getId(), other.usuario.getId());
	}
}
