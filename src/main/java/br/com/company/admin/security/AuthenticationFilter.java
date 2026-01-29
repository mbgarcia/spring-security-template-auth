package br.com.company.admin.security;

import br.com.company.admin.config.SpringApplicationContext;
import br.com.company.admin.dto.UsuarioAutenticacaoRequestDTO;
import br.com.company.admin.dto.UsuarioAutenticadoResponseDTO;
import br.com.company.admin.entity.Usuario;
import br.com.company.admin.service.UsuarioService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class AuthenticationFilter extends UsernamePasswordAuthenticationFilter {
    private static Logger logger = LoggerFactory.getLogger(AuthenticationFilter.class);
	
    private final AuthenticationManager authenticationManager;

    public AuthenticationFilter(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }
    
    @Override
    public Authentication attemptAuthentication(final HttpServletRequest req,
                                                final HttpServletResponse res) throws AuthenticationException {
        try {

			if ("OPTIONS".equalsIgnoreCase(req.getMethod())) {
				res.setStatus(HttpServletResponse.SC_NO_CONTENT);
				return null;
			}

            UsuarioAutenticacaoRequestDTO credenciais = new ObjectMapper()
					.readValue(req.getInputStream(), UsuarioAutenticacaoRequestDTO.class);

			logger.debug("Autenticacao: {}", credenciais.getEmail());

			return authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(
							credenciais.getEmail(),
							credenciais.getSenha(),
							new ArrayList<>())
			);

        }catch (IOException e) {
			logger.error("Erro ao ler o corpo da requisição", e);
			throw new AuthenticationServiceException("Erro ao processar a requisição", e);
		} catch (AuthenticationException e) {
			logger.warn("Falha na autenticação para o email: {}", e.getMessage());
			throw e;
		} catch (Exception e) {
			logger.error("Erro inesperado na autenticação", e);
			throw new AuthenticationServiceException("Erro interno no servidor", e);
		}
    }
    
    @Override
    protected void successfulAuthentication(HttpServletRequest req,
                                            HttpServletResponse res,
                                            FilterChain chain,
                                            Authentication auth) throws IOException, ServletException {
    	
    	String userName = ((User) auth.getPrincipal()).getUsername();

    	logger.debug("Usuário Autenticado: {} ", userName);

		UsuarioService usuarioService = (UsuarioService) SpringApplicationContext.getBean("usuarioService");
		
		Usuario usuario = usuarioService.buscarPeloEmail(userName);

		
		Map<String, Object> claims = new HashMap<>();
		claims.put("authorities", auth.getAuthorities());
		
		String token = SecurityUtil.getToken(userName, claims);

		ServletOutputStream stream = res.getOutputStream();

		UsuarioAutenticadoResponseDTO success = UsuarioAutenticadoResponseDTO.builder()
									.token(token)
									.build();
		
		ObjectMapper mapper = new ObjectMapper();
		
		try (BufferedOutputStream out = new BufferedOutputStream(stream)) {
			out.write(mapper.writeValueAsString(success).getBytes());
		}
		
		res.addHeader("UserID", usuario.getId().toString());
    }  
    
    private boolean isPreflight(HttpServletRequest request) {
        return "OPTIONS".equals(request.getMethod());
    }    
    
}
