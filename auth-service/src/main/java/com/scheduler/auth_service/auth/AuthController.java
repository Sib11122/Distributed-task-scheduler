package com.scheduler.auth_service.auth;

import com.scheduler.auth_service.dto.AuthResponse;
import com.scheduler.auth_service.dto.LoginRequest;
import com.scheduler.auth_service.dto.MeResponse;
import com.scheduler.auth_service.dto.RegisterRequest;
import com.scheduler.auth_service.user.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final UserRepository userRepo;

    public AuthController(AuthService authService, UserRepository userRepo) {
        this.authService = authService;
        this.userRepo = userRepo;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest req) {
        authService.register(req);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest req) {
        return ResponseEntity.ok(authService.login(req));
    }

    @GetMapping("/me")
    public ResponseEntity<MeResponse> me(Authentication authentication) {
        Long userId = (Long) authentication.getPrincipal();
        var user = userRepo.findById(userId).orElseThrow();
        return ResponseEntity.ok(new MeResponse(user.getId(), user.getEmail(), user.getRole().name()));
    }
}
