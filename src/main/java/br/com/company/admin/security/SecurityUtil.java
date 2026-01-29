package br.com.company.admin.security;

import br.com.company.admin.config.AppProperties;
import br.com.company.admin.config.SpringApplicationContext;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import java.security.Key;
import java.sql.Date;
import java.util.Map;

public class SecurityUtil {
    public static final long EXPIRATION_TIME = 1*24*60*60*1000; // 1 day
    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String HEADER_STRING = "Authorization";

    public static Key getTokenSecret() {
        AppProperties appProperties = (AppProperties) SpringApplicationContext.getBean("appProperties");

        return Keys.hmacShaKeyFor(appProperties.getTokenSecret().getBytes());
    }

    public static String extractUserInfo(String token) {
        token = token.replace(TOKEN_PREFIX, "");

        return Jwts.parserBuilder()
                .setSigningKey(getTokenSecret())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();

    }

    public static Claims extractAuthorities(String token) {
        token = token.replace(TOKEN_PREFIX, "");

        Jws<Claims> claims = Jwts.parserBuilder()
                .setSigningKey(getTokenSecret())
                .build()
                .parseClaimsJws(token);

        return claims.getBody();
    }


    public static String getToken(String username, Map<String, Object> claims) {
        return Jwts.builder()
                .setSubject(username)
                .setExpiration(new Date(System.currentTimeMillis() + SecurityUtil.EXPIRATION_TIME))
                .signWith(getTokenSecret(), SignatureAlgorithm.HS512)
                .addClaims(claims)
                .compact();
    }
}
