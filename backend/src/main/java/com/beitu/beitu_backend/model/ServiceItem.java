package com.beitu.beitu_backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "services")
public class ServiceItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private String title;
    private String summary;
    private String details;   // one bullet per line
    private String image;     // /images/x.jpg or /media/uuid.jpg
    @Column(nullable = false) private int sortOrder;
    @Column(nullable = false) private boolean published = true;

    public Long getId() { return id; }
    public String getTitle() { return title; }     public void setTitle(String v) { title = v; }
    public String getSummary() { return summary; } public void setSummary(String v) { summary = v; }
    public String getDetails() { return details; } public void setDetails(String v) { details = v; }
    public String getImage() { return image; }     public void setImage(String v) { image = v; }
    public int getSortOrder() { return sortOrder; } public void setSortOrder(int v) { sortOrder = v; }
    public boolean isPublished() { return published; } public void setPublished(boolean v) { published = v; }
}
