package br.com.company.admin.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties
public class AppProperties {
	
	@Value("${security.jwt.token.secret:secret}")
    private String tokenSecret;
	

    public String getTokenSecret() {
		return tokenSecret;
	}
}
