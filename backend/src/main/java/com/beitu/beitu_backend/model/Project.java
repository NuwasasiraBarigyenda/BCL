package com.beitu.beitu_backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "projects")
public class Project {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private String title;
    private String client;
    @Column(nullable = false) private String category;  // civil | design | energy | ict
    @Column(nullable = false) private String status;    // ONGOING | COMPLETED | FEATURED
    private String description;
    private String image;
    @Column(nullable = false) private int sortOrder;
    @Column(nullable = false) private boolean published = true;

    public Long getId() { return id; }
    public String getTitle() { return title; }       public void setTitle(String v) { title = v; }
    public String getClient() { return client; }     public void setClient(String v) { client = v; }
    public String getCategory() { return category; } public void setCategory(String v) { category = v; }
    public String getStatus() { return status; }     public void setStatus(String v) { status = v; }
    public String getDescription() { return description; } public void setDescription(String v) { description = v; }
    public String getImage() { return image; }       public void setImage(String v) { image = v; }
    public int getSortOrder() { return sortOrder; }  public void setSortOrder(int v) { sortOrder = v; }
    public boolean isPublished() { return published; } public void setPublished(boolean v) { published = v; }
}
