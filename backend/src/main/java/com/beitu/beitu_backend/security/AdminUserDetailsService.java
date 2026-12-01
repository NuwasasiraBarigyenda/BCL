package com.beitu.beitu_backend.security;

import com.beitu.beitu_backend.model.AdminUser;
import com.beitu.beitu_backend.repository.AdminUserRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AdminUserDetailsService implements UserDetailsService {
    private final AdminUserRepository users;
    private final LoginAttemptService attempts;

    public AdminUserDetailsService(AdminUserRepository users, LoginAttemptService attempts) {
        this.users = users; this.attempts = attempts;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AdminUser u = users.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("not found"));
        return User.withUsername(u.getUsername())
                .password(u.getPasswordHash())
                .roles("ADMIN")                              // becomes ROLE_ADMIN
                .accountLocked(attempts.isLocked(username))  // lockout after repeated failures
                .build();
    }
}
