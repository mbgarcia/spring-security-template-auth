package br.com.company.admin.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource("classpath:mail.properties")
public class MailProperties {
	
	@Value("${sender}")
	private String remetente;

	@Value("${domain}")
	private String dominio;

	@Value("${password.reset.endpoint}")
	private String passwordResetEndpoint;

	public String getRemetente() {
		return remetente;
	}

	public String getDominio() {
        return dominio;
	}

	public String getPasswordResetEndpoint() {
		return passwordResetEndpoint;
	}
}
