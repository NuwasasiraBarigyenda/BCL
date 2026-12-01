package com.beitu.beitu_backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "credentials")
public class Credential {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private String label;
    @Column(name = "cred_value", nullable = false) private String value;
    @Column(nullable = false) private int sortOrder;

    public Long getId() { return id; }
    public String getLabel() { return label; }   public void setLabel(String v) { label = v; }
    public String getValue() { return value; }   public void setValue(String v) { value = v; }
    public int getSortOrder() { return sortOrder; } public void setSortOrder(int v) { sortOrder = v; }
}
