package com.prakashcloud.identity;

import com.prakashcloud.security.JwtService;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;
import java.util.UUID;

@Service
public class AuthService {
    private final AppUserRepository users;
    private final JdbcTemplate jdbc;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(AppUserRepository users, JdbcTemplate jdbc,
                       PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.users = users;
        this.jdbc = jdbc;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public AuthResponse register(String email, String displayName, String password) {
        String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);
        if (users.existsByEmailNormalized(normalizedEmail)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "An account with this email already exists");
        }
        UUID userId = UUID.randomUUID();
        String safeName = displayName.trim();
        AppUser user = new AppUser(userId, email.trim(), normalizedEmail,
                passwordEncoder.encode(password), safeName);
        users.saveAndFlush(user);

        UUID tenantId = UUID.randomUUID();
        String slug = "workspace-" + tenantId.toString().substring(0, 8);
        jdbc.update("INSERT INTO tenants (id, name, slug, status) VALUES (?, ?, ?, 'ACTIVE')",
                tenantId, safeName + "'s workspace", slug);
        jdbc.update("INSERT INTO tenant_memberships (id, tenant_id, user_id, role) VALUES (?, ?, ?, 'OWNER')",
                UUID.randomUUID(), tenantId, userId);

        return new AuthResponse(userId, email.trim(), safeName,
                jwtService.issueAccessToken(userId, normalizedEmail), "Bearer",
                jwtService.getAccessTokenSeconds());
    }

    @Transactional(readOnly = true)
    public AuthResponse login(String email, String password) {
        String normalizedEmail = email.trim().toLowerCase(Locale.ROOT);
        AppUser user = users.findByEmailNormalized(normalizedEmail)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password"));
        if (!"ACTIVE".equals(user.getStatus()) || !passwordEncoder.matches(password, user.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password");
        }
        return new AuthResponse(user.getId(), user.getEmail(), user.getDisplayName(),
                jwtService.issueAccessToken(user.getId(), user.getEmailNormalized()), "Bearer",
                jwtService.getAccessTokenSeconds());
    }
}
