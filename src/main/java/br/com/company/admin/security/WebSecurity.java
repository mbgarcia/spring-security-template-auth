package br.com.company.admin.security;

import br.com.company.admin.service.UsuarioService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.Arrays;

@Configuration
@EnableWebSecurity
public class WebSecurity {
	private final BCryptPasswordEncoder bCryptPasswordEncoder;
	private final UsuarioService usuarioService;

	public WebSecurity(BCryptPasswordEncoder bCryptPasswordEncoder, UsuarioService usuarioService) {
		this.bCryptPasswordEncoder = bCryptPasswordEncoder;
		this.usuarioService = usuarioService;
	}

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http, PermissionAuthorizationManager permissionAuthorizationManager) throws Exception {
		AuthenticationManagerBuilder authenticationManagerBuilder = http.getSharedObject(AuthenticationManagerBuilder.class);
		authenticationManagerBuilder.userDetailsService(usuarioService).passwordEncoder(bCryptPasswordEncoder);
		AuthenticationManager authenticationManager = authenticationManagerBuilder.build();

		http
				.httpBasic(AbstractHttpConfigurer::disable)
				.csrf(AbstractHttpConfigurer::disable)
				.headers(headers -> headers.frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin))
				.authorizeHttpRequests((authz) -> authz
						.requestMatchers("/v2/api-docs", "/configuration/**", "/actuator/**", "/swagger*/**", "/webjars/**").permitAll()
						.requestMatchers("/h2-console/**").permitAll()
						.requestMatchers(HttpMethod.POST, "/v1/usuarios/senha/esqueci/").permitAll()
						.requestMatchers(HttpMethod.POST, "/v1/usuarios/senha/esqueci/nova/").permitAll()
                        .requestMatchers("/v1/**").access(permissionAuthorizationManager)
						.anyRequest().authenticated()
				)
				.addFilterBefore(new CorsFilter(corsConfigurationSource()), AuthenticationFilter.class)
				.authenticationManager(authenticationManager)
				.addFilter(getAuthenticationFilter(authenticationManager))
				.addFilter(new AuthorizationFilter(authenticationManager, usuarioService));
		return http.build();
	}

    protected AuthenticationFilter getAuthenticationFilter(AuthenticationManager authenticationManager) throws Exception {
    	final AuthenticationFilter filter = new AuthenticationFilter(authenticationManager);
    	filter.setFilterProcessesUrl("/v1/usuarios/autenticar");
    	return filter;
    }
	@Bean
    CorsConfigurationSource corsConfigurationSource() {
		CorsConfiguration configuration = new CorsConfiguration();
		configuration.setAllowedOrigins(Arrays.asList("*"));
		configuration.setAllowedHeaders(Arrays.asList("*"));
		configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS",  "HEAD", "TRACE", "CONNECT"));
		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", configuration);
		return source;
	}
}
