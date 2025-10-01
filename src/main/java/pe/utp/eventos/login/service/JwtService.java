package pe.utp.eventos.login.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Base64;
import java.util.Date;
import java.util.Map;

@Service
public class JwtService {

    @Value("${app.jwt.secret}")
    private String secret;

    @Value("${app.jwt.issuer}")
    private String issuer;

    @Value("${app.jwt.access-exp-min}")
    private long accessExpMin;

    private SecretKey key;

    @PostConstruct
    void init() {
        byte[] raw = Base64.getDecoder().decode(secret);
        this.key = Keys.hmacShaKeyFor(raw);
    }

    public String generateAccessToken(String subject, Map<String,Object> claims) {
        Instant now = Instant.now();
        Instant exp = now.plusSeconds(accessExpMin * 60);
        return Jwts.builder()
                .subject(subject)
                .issuer(issuer)
                .issuedAt(Date.from(now))
                .expiration(Date.from(exp))
                .claims(claims) // incluirá type=access y, si quieres, nombre/uid
                .signWith(key)
                .compact();
    }

    public long getAccessExpSeconds() { return accessExpMin * 60; }
}
