package dev.gabryel.chatpersona.user.infrastructure.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import dev.gabryel.chatpersona.user.application.security.AuthUser;
import dev.gabryel.chatpersona.user.application.security.TokenProvider;
import dev.gabryel.chatpersona.user.domain.User;
import dev.gabryel.chatpersona.user.domain.UserRole;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Component
public class JwtTokenProvider implements TokenProvider {
    private final Algorithm algorithm;

    public JwtTokenProvider(@Value("${JWT_SECRET}") String secret) {
        this.algorithm = Algorithm.HMAC256(secret);
    }

    @Override
    public String generateToken(User user) {
        return JWT.create()
                .withClaim("userId", user.getId().toString())
                .withSubject(user.getEmail())
                .withClaim("role", user.getRole().toString())
                .withIssuedAt(Instant.now())
                .withExpiresAt(Instant.now().plusSeconds(86400))
                .sign(algorithm);
    }

    @Override
    public Optional<AuthUser> validateToken(String token) {
        try {
            DecodedJWT decode = JWT.require(algorithm).build().verify(token);
            return Optional.of(
              new AuthUser(
                      UUID.fromString(decode.getClaim("userId").asString()),
                      decode.getSubject(),
                      UserRole.valueOf(
                              decode.getClaim("role").asString()
                      )
              )
            );
        } catch (JWTVerificationException ex) {
            return Optional.empty();    
        }
    }
}
