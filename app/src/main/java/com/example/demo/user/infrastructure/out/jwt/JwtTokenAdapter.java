package com.example.demo.user.infrastructure.out.jwt;

import com.example.demo.user.domain.model.TokenPayLoad;
import com.example.demo.user.domain.model.User;
import com.example.demo.user.domain.port.out.TokenProviderPort;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Optional;
import java.util.Set;

@Component
public class JwtTokenAdapter implements TokenProviderPort {

    private final SecretKey signingKey;
    private final long expirationInMS = 60*60*1000;

    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(JwtTokenAdapter.class);

    public JwtTokenAdapter(@Value("${app.jwt.secret}") String jwtSecret){
        if (jwtSecret == null || jwtSecret.isBlank()) {
            throw new IllegalArgumentException("JWT Secret must be configured and cannot be blank");
        }
        byte[] keyBytes = Decoders.BASE64.decode(jwtSecret);
        this.signingKey = Keys.hmacShaKeyFor(keyBytes);
    }

    //email som subject - unik och permanent.
    @Override
    public String generateToken(User user) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expirationInMS);
        return Jwts.builder()
                .subject(user.getEmail())
                .claim("username", user.getUsername())
                .claim("roles", user.getRoles()) //Set<String> getRoles()
                .issuedAt(now)
                .expiration(expiryDate)
                .signWith(this.signingKey)
                .compact();
    }

    @Override
    public Optional<TokenPayLoad> extractPayLoad(String token) {
        try{
            Claims claims = Jwts.parser()
                    .verifyWith(this.signingKey)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();

            String email = claims.getSubject();
            String username = claims.get("username", String.class);
            @SuppressWarnings("unchecked")
            java.util.List<String> rolesList = claims.get("roles", java.util.List.class);
            Set<String> roles = rolesList != null ? Set.copyOf(rolesList) : Set.of();

            return Optional.of(new TokenPayLoad(email,username,roles));

        } catch (JwtException | IllegalArgumentException e) {
            System.err.println("JWT extraction failed: " + e.getMessage());
            //DEBUG
            System.out.println("DEBUG: tomt om token är ogiltigt eller utgången");
            log.error("JWT extraction failed: {}", e.getMessage());
            return Optional.empty();
        }
    }

    //TEST
    public static void main(String[] args){

        String secret = "T7LmBhj3txqOs9Iy0zL71AAL/bB0b5G2fSMO/8fXHLQ=";
        JwtTokenAdapter jwtTokenAdapter = new JwtTokenAdapter(secret);

        User user1 = new User("user1","password1","user1@hotmail.com", Set.of("ROLE_USER", "ROLE_ADMIN"));
        User user2 = new User("user2","password2","user2@hotmail.com", Set.of("ROLE_USER"));

        String tokenUser1 = jwtTokenAdapter.generateToken(user1);
        Optional<TokenPayLoad> tokenPayLoad = jwtTokenAdapter.extractPayLoad(tokenUser1);

        //do not use .get, use ifPresentOrElse(), .get throw NoSuchElementException, and it crashes whole application.
        tokenPayLoad.ifPresentOrElse(
                payload -> {
                    System.out.println("token: " + payload);
                    System.out.println("rawToken: " + tokenUser1);
                    System.out.println("username: " + payload.username());
                    System.out.println("email: " + payload.email());
                    System.out.println("roles: " + payload.roles());
                },
                () -> System.out.println("Could not read the token")
        );
    }
}
