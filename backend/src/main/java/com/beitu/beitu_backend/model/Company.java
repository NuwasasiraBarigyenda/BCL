package com.beitu.beitu_backend.model;

import jakarta.persistence.*;

/** Single-row table (id = 1) holding the public company profile. */
@Entity
@Table(name = "company")
public class Company {
    @Id private Long id = 1L;
    private String name, tagline, established, address, poBox, phone1, phone2, email, website, about, mission;

    public Long getId() { return id; }
    public String getName() { return name; }           public void setName(String v) { name = v; }
    public String getTagline() { return tagline; }     public void setTagline(String v) { tagline = v; }
    public String getEstablished() { return established; } public void setEstablished(String v) { established = v; }
    public String getAddress() { return address; }     public void setAddress(String v) { address = v; }
    public String getPoBox() { return poBox; }         public void setPoBox(String v) { poBox = v; }
    public String getPhone1() { return phone1; }       public void setPhone1(String v) { phone1 = v; }
    public String getPhone2() { return phone2; }       public void setPhone2(String v) { phone2 = v; }
    public String getEmail() { return email; }         public void setEmail(String v) { email = v; }
    public String getWebsite() { return website; }     public void setWebsite(String v) { website = v; }
    public String getAbout() { return about; }         public void setAbout(String v) { about = v; }
    public String getMission() { return mission; }     public void setMission(String v) { mission = v; }
}
