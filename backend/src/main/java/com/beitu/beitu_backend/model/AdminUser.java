package com.beitu.beitu_backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "admin_users")
public class AdminUser {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String username;
    @Column(nullable = false)
    private String passwordHash;
    @Column(nullable = false)
    private boolean mustChange = true;

    protected AdminUser() {}
    public AdminUser(String username, String passwordHash) { this.username = username; this.passwordHash = passwordHash; }

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String h) { this.passwordHash = h; }
    public boolean isMustChange() { return mustChange; }
    public void setMustChange(boolean m) { this.mustChange = m; }
}
