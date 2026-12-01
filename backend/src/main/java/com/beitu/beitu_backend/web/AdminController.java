package com.beitu.beitu_backend.web;

import com.beitu.beitu_backend.dto.Dto.*;
import com.beitu.beitu_backend.service.ContentService;
import com.beitu.beitu_backend.service.InquiryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Every route under /api/admin/** requires ROLE_ADMIN (enforced in SecurityConfig). */
@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final ContentService content;
    private final InquiryService inquiries;

    public AdminController(ContentService content, InquiryService inquiries) { this.content = content; this.inquiries = inquiries; }

    // company profile
    @GetMapping("/company") public CompanyDto company() { return content.company(); }
    @PutMapping("/company") public CompanyDto updateCompany(@Valid @RequestBody CompanyDto d) { return content.updateCompany(d); }

    // credentials / certifications
    @GetMapping("/credentials") public List<CredentialDto> credentials() { return content.listCredentials(); }
    @PostMapping("/credentials") public CredentialDto addCredential(@Valid @RequestBody CredentialDto d) { return content.saveCredential(null, d); }
    @PutMapping("/credentials/{id}") public CredentialDto editCredential(@PathVariable Long id, @Valid @RequestBody CredentialDto d) { return content.saveCredential(id, d); }
    @DeleteMapping("/credentials/{id}") public void deleteCredential(@PathVariable Long id) { content.deleteCredential(id); }

    // key people
    @GetMapping("/team") public List<TeamDto> team() { return content.listTeam(); }
    @PostMapping("/team") public TeamDto addTeam(@Valid @RequestBody TeamDto d) { return content.saveTeam(null, d); }
    @PutMapping("/team/{id}") public TeamDto editTeam(@PathVariable Long id, @Valid @RequestBody TeamDto d) { return content.saveTeam(id, d); }
    @DeleteMapping("/team/{id}") public void deleteTeam(@PathVariable Long id) { content.deleteTeam(id); }

    // services
    @GetMapping("/services") public List<ServiceDto> services() { return content.listServices(); }
    @PostMapping("/services") public ServiceDto addService(@Valid @RequestBody ServiceDto d) { return content.saveService(null, d); }
    @PutMapping("/services/{id}") public ServiceDto editService(@PathVariable Long id, @Valid @RequestBody ServiceDto d) { return content.saveService(id, d); }
    @DeleteMapping("/services/{id}") public void deleteService(@PathVariable Long id) { content.deleteService(id); }

    // projects
    @GetMapping("/projects") public List<ProjectDto> projects() { return content.listProjects(); }
    @PostMapping("/projects") public ProjectDto addProject(@Valid @RequestBody ProjectDto d) { return content.saveProject(null, d); }
    @PutMapping("/projects/{id}") public ProjectDto editProject(@PathVariable Long id, @Valid @RequestBody ProjectDto d) { return content.saveProject(id, d); }
    @DeleteMapping("/projects/{id}") public void deleteProject(@PathVariable Long id) { content.deleteProject(id); }

    // inquiries and quote requests
    @GetMapping("/inquiries") public List<InquiryDto> inquiries(@RequestParam(required = false) String status) { return inquiries.list(status); }
    @PatchMapping("/inquiries/{id}") public InquiryDto setStatus(@PathVariable Long id, @Valid @RequestBody StatusUpdate s) { return inquiries.setStatus(id, s.status()); }
    @DeleteMapping("/inquiries/{id}") public void deleteInquiry(@PathVariable Long id) { inquiries.delete(id); }
}
