package com.SehajDeep.api_gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http)
      throws Exception {
    http.csrf(AbstractHttpConfigurer::disable)
        .authorizeHttpRequests(authz
                               -> authz
                                      .requestMatchers("/auth/login",
                                                       "/auth/register",
                                                       "/actuator/**")
                                      .permitAll()
                                      .anyRequest()
                                      .authenticated())
        .oauth2ResourceServer(
            oauth2
            -> oauth2.jwt(
                jwt
                -> jwt.jwkSetUri(
                    "http://auth-service:8084/.well-known/jwks.json")));

    return http.build();
  }
}
