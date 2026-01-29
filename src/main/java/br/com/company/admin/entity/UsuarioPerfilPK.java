package br.com.company.admin.entity;

import java.io.Serializable;
import java.util.Objects;

public class UsuarioPerfilPK implements Serializable {
	private static final long serialVersionUID = 1L;

	private Long usuario;
	
	private Long perfil;

	public Long getUsuario() {
		return usuario;
	}

	public void setUsuario(Long usuario) {
		this.usuario = usuario;
	}

	public Long getPerfil() {
		return perfil;
	}

	public void setPerfil(Long perfil) {
		this.perfil = perfil;
	}

	@Override
	public int hashCode() {
		return Objects.hash(perfil, usuario);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		UsuarioPerfilPK other = (UsuarioPerfilPK) obj;
		return perfil == other.perfil && usuario == other.usuario;
	}
}
