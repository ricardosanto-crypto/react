package br.com.ricvon.imageliteapi.application.jwt;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import br.com.ricvon.imageliteapi.domain.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

class JwtServiceTest {

    private final SecretKeyGenerator secretKeyGenerator = new SecretKeyGenerator();
    private final JwtService jwtService = new JwtService(secretKeyGenerator);

    @Test
    void generateTokenShouldKeepSubjectExpirationAndCustomClaims() {
        User user = User.builder()
                .id("user-id")
                .name("User Name")
                .email("user@example.com")
                .build();

        String token = jwtService.generateToken(user).getAccessToken();
        Claims claims = Jwts.parser()
                .verifyWith(secretKeyGenerator.getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();

        assertThat(claims.getSubject()).isEqualTo("user@example.com");
        assertThat(claims.getExpiration()).isAfter(claims.getIssuedAt() == null
                ? new java.util.Date()
                : claims.getIssuedAt());
        assertThat(claims.get("name", String.class)).isEqualTo("User Name");
        assertThat(claims.get("id", String.class)).isEqualTo("user-id");
    }
}
