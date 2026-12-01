package com.beitu.beitu_backend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "inquiries")
public class Inquiry {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private String kind;     // INQUIRY | QUOTE
    @Column(nullable = false) private String name;
    private String organisation, phone, email, serviceName, location, timeline, subject;
    @Column(nullable = false) private String message;
    @Column(nullable = false) private String status = "NEW"; // NEW | REVIEWED | ARCHIVED
    @Column(nullable = false) private LocalDateTime createdAt = LocalDateTime.now();

    public Long getId() { return id; }
    public String getKind() { return kind; }               public void setKind(String v) { kind = v; }
    public String getName() { return name; }               public void setName(String v) { name = v; }
    public String getOrganisation() { return organisation; } public void setOrganisation(String v) { organisation = v; }
    public String getPhone() { return phone; }             public void setPhone(String v) { phone = v; }
    public String getEmail() { return email; }             public void setEmail(String v) { email = v; }
    public String getServiceName() { return serviceName; } public void setServiceName(String v) { serviceName = v; }
    public String getLocation() { return location; }       public void setLocation(String v) { location = v; }
    public String getTimeline() { return timeline; }       public void setTimeline(String v) { timeline = v; }
    public String getSubject() { return subject; }         public void setSubject(String v) { subject = v; }
    public String getMessage() { return message; }         public void setMessage(String v) { message = v; }
    public String getStatus() { return status; }           public void setStatus(String v) { status = v; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
