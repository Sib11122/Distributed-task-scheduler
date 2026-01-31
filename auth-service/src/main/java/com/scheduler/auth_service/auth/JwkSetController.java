package com.scheduler.auth_service.auth;

import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.scheduler.auth_service.security.JwtService;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JwkSetController {

  @Autowired private JwtService jwtService;

  @GetMapping("/.well-known/jwks.json")
  public Map<String, Object> getJwkSet() {
    RSAKey rsaKey = new RSAKey.Builder(jwtService.getPublicKey())
                        .keyID("rsa-key-id")
                        .build();
    JWKSet jwkSet = new JWKSet(rsaKey);
    return jwkSet.toJSONObject();
  }
}
