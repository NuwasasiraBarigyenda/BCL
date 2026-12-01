package com.beitu.beitu_backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "team_members")
public class TeamMember {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private String name;
    @Column(nullable = false) private String role;
    @Column(nullable = false) private int sortOrder;

    public Long getId() { return id; }
    public String getName() { return name; }   public void setName(String v) { name = v; }
    public String getRole() { return role; }   public void setRole(String v) { role = v; }
    public int getSortOrder() { return sortOrder; } public void setSortOrder(int v) { sortOrder = v; }
}
