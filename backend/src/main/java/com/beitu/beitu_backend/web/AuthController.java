package com.beitu.beitu_backend.web;

import com.beitu.beitu_backend.dto.Dto.MeDto;
import com.beitu.beitu_backend.dto.Dto.PasswordChange;
import com.beitu.beitu_backend.model.AdminUser;
import com.beitu.beitu_backend.repository.AdminUserRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
public class AuthController {
    private final AdminUserRepository users;
    private final PasswordEncoder encoder;

    public AuthController(AdminUserRepository users, PasswordEncoder encoder) { this.users = users; this.encoder = encoder; }

    /** The JavaScript asks for a fresh CSRF token before every login/admin write and sends it in a header. */
    @GetMapping("/api/csrf")
    public Map<String, String> csrf(CsrfToken token) {
        return Map.of("headerName", token.getHeaderName(), "token", token.getToken());
    }

    @GetMapping("/api/admin/me")
    public MeDto me(Authentication auth) {
        AdminUser u = users.findByUsername(auth.getName()).orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));
        return new MeDto(u.getUsername(), u.isMustChange());
    }

    @PostMapping("/api/admin/password")
    public Map<String, String> changePassword(Authentication auth, @Valid @RequestBody PasswordChange body) {
        AdminUser u = users.findByUsername(auth.getName()).orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));
        if (!encoder.matches(body.current(), u.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Current password is incorrect");
        }
        if (body.next().equals(body.current()) || body.next().equalsIgnoreCase(u.getUsername())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Choose a different password");
        }
        u.setPasswordHash(encoder.encode(body.next()));
        u.setMustChange(false);
        users.save(u);
        return Map.of("status", "changed");
    }
}
