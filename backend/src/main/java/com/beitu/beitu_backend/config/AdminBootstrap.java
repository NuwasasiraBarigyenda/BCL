package com.beitu.beitu_backend.config;

import com.beitu.beitu_backend.model.AdminUser;
import com.beitu.beitu_backend.repository.AdminUserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/** Creates the first admin account on an empty database. The password is read from configuration, never stored in code paths other than the dev default. */
@Component
public class AdminBootstrap implements ApplicationRunner {
    private static final Logger log = LoggerFactory.getLogger(AdminBootstrap.class);
    private static final String DEV_DEFAULT = "ChangeMe-2026!";

    private final AdminUserRepository users;
    private final PasswordEncoder encoder;
    private final String username, password;
    private final boolean production;

    public AdminBootstrap(AdminUserRepository users, PasswordEncoder encoder,
                          @Value("${app.admin.username}") String username,
                          @Value("${app.admin.password}") String password,
                          @Value("${app.production:false}") boolean production) {
        this.users = users; this.encoder = encoder; this.username = username; this.password = password; this.production = production;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (users.count() > 0) return;
        if (production && DEV_DEFAULT.equals(password)) {
            throw new IllegalStateException("Refusing to start: set ADMIN_PASSWORD when APP_PRODUCTION=true.");
        }
        users.save(new AdminUser(username, encoder.encode(password)));
        log.warn("Created first admin account '{}'. Log in and change the password immediately.", username);
    }
}
