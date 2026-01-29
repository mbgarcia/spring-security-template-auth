package br.com.company.admin.config;

import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

public class SpringSecurityAuditorAware implements AuditorAware<String>{

	@Override
	public Optional<String> getCurrentAuditor() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		
		String principal = authentication != null && authentication.getPrincipal() != null 
				? (String) authentication.getPrincipal() 
				: "";
		
		return Optional.of(principal);
	}
}
