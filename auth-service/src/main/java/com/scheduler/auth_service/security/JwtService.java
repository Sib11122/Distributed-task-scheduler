package com.scheduler.auth_service.security;

import io.jsonwebtoken.Jwts;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.time.Instant;
import java.util.Date;
import java.util.Map;
import org.springframework.stereotype.Service;


@Service
public class JwtService {

  private final JwtProperties props;
  private final RSAPrivateKey privateKey;
  private final RSAPublicKey publicKey;

  public JwtService(JwtProperties props) throws NoSuchAlgorithmException {
    this.props = props;
    KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
    keyPairGenerator.initialize(2048);
    KeyPair keyPair = keyPairGenerator.generateKeyPair();
    this.privateKey = (RSAPrivateKey)keyPair.getPrivate();
    this.publicKey = (RSAPublicKey)keyPair.getPublic();
  }

  public String generateToken(Long userId, String email, String role) {
    Instant now = Instant.now();
    Instant exp = now.plusSeconds(props.accessTokenMinutes() * 60);

    return Jwts.builder()
        .subject(String.valueOf(userId))
        .claims(Map.of("email", email, "role", role))
        .issuedAt(Date.from(now))
        .expiration(Date.from(exp))
        .signWith(privateKey)
        .compact();
  }

  public Long getUserId(String token) {
    String sub = Jwts.parser()
                     .verifyWith(publicKey)
                     .build()
                     .parseSignedClaims(token)
                     .getPayload()
                     .getSubject();
    return Long.parseLong(sub);
  }

  public RSAPublicKey getPublicKey() { return publicKey; }
}
