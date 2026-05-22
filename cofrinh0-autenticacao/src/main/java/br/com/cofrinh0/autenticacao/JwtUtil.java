package br.com.cofrinh0.autenticacao;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    @Value("${cofrinh0.jwt.secret}")
    private String secret;

    @Value("${cofrinh0.jwt.expiracao-ms}")
    private long expiracaoMs;

    private Key chave;

    @PostConstruct
    public void init() {
        this.chave = Keys.hmacShaKeyFor(secret.getBytes());
    }

    public String gerarToken(final Long usuarioId, final String email) {
        final Date agora = new Date();
        final Date expiracao = new Date(agora.getTime() + expiracaoMs);

        return Jwts.builder()
                .setSubject(String.valueOf(usuarioId))
                .claim("email", email)
                .setIssuedAt(agora)
                .setExpiration(expiracao)
                .signWith(chave, SignatureAlgorithm.HS256)
                .compact();
    }

    public Long extrairUsuarioId(final String token) {
        final Claims claims = extrairClaims(token);
        return Long.valueOf(claims.getSubject());
    }

    public String extrairEmail(final String token) {
        final Claims claims = extrairClaims(token);
        return claims.get("email", String.class);
    }

    public boolean validarToken(final String token) {
        try {
            extrairClaims(token);
            return true;
        } catch (final Exception e) {
            return false;
        }
    }

    private Claims extrairClaims(final String token) {
        return Jwts.parserBuilder()
                .setSigningKey(chave)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
