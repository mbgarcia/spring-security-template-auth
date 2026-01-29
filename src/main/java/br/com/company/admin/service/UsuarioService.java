package br.com.company.admin.service;

import br.com.company.admin.entity.Perfil;
import br.com.company.admin.entity.Permissao;
import br.com.company.admin.entity.Usuario;
import br.com.company.admin.exception.BusinessException;
import br.com.company.admin.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService implements UserDetailsService {
    @Autowired
    UsuarioRepository repository;

    @Transactional
    public Usuario buscarPeloId(Long id) {
        return this.repository.findById(id).orElseThrow(() -> new BusinessException("Usuario não encontrado!"));
    }

    public Usuario buscarPeloEmail(String email) {
        return this.repository.findByEmail(email).orElseThrow(() -> new BusinessException("Usuario não encontrado!"));
    }

    @Transactional
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = this.buscarPeloEmail(username);

        if (Boolean.FALSE.equals(usuario.getAtivo())) {
            throw new UsernameNotFoundException(username);
        }

        List<Perfil> perfis = new ArrayList<>();

        usuario.getUsuarioPerfilLink().stream().forEach(up -> perfis.add(up.getPerfil()));

        Collection<GrantedAuthority> grupos = perfis.stream()
                .flatMap(perfil -> perfil.getPermissoes().stream())
                .filter(Permissao::getAtivo)
                .filter(permissao -> permissao.getRecurso().isAtivo())
                .map(permissao -> new SimpleGrantedAuthority(permissao.getRecurso().getUrl()))
                .collect(Collectors.toSet());

        return new User(usuario.getEmail(), usuario.getSenha(), grupos);
    }
}
