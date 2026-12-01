package com.beitu.beitu_backend.service;

import com.beitu.beitu_backend.dto.Dto.*;
import com.beitu.beitu_backend.model.*;
import com.beitu.beitu_backend.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

/** Reads and writes everything the public site shows. Admin edits are visible to visitors immediately. */
@Service
@Transactional
public class ContentService {
    private final CompanyRepository company;
    private final CredentialRepository credentials;
    private final TeamMemberRepository team;
    private final ServiceItemRepository services;
    private final ProjectRepository projects;

    public ContentService(CompanyRepository c, CredentialRepository cr, TeamMemberRepository t,
                          ServiceItemRepository s, ProjectRepository p) {
        company = c; credentials = cr; team = t; services = s; projects = p;
    }

    private static ResponseStatusException notFound() { return new ResponseStatusException(HttpStatus.NOT_FOUND); }
    private static int order(Integer v) { return v == null ? 0 : v; }
    private static String clean(String v) { return v == null || v.isBlank() ? null : v.strip(); }

    // ---------- public ----------
    @Transactional(readOnly = true)
    public SiteDto site() {
        return new SiteDto(company(), listCredentials(), listTeam(),
                services.findByPublishedTrueOrderBySortOrderAscIdAsc().stream().map(this::toDto).toList(),
                projects.findByPublishedTrueOrderBySortOrderAscIdAsc().stream().map(this::toDto).toList());
    }

    // ---------- company ----------
    @Transactional(readOnly = true)
    public CompanyDto company() {
        Company c = company.findById(1L).orElseThrow(ContentService::notFound);
        return new CompanyDto(c.getName(), c.getTagline(), c.getEstablished(), c.getAddress(), c.getPoBox(),
                c.getPhone1(), c.getPhone2(), c.getEmail(), c.getWebsite(), c.getAbout(), c.getMission());
    }

    public CompanyDto updateCompany(CompanyDto d) {
        Company c = company.findById(1L).orElseGet(Company::new);
        c.setName(d.name().strip()); c.setTagline(clean(d.tagline())); c.setEstablished(clean(d.established()));
        c.setAddress(clean(d.address())); c.setPoBox(clean(d.poBox())); c.setPhone1(clean(d.phone1()));
        c.setPhone2(clean(d.phone2())); c.setEmail(clean(d.email())); c.setWebsite(clean(d.website()));
        c.setAbout(clean(d.about())); c.setMission(clean(d.mission()));
        company.save(c);
        return company();
    }

    // ---------- credentials ----------
    @Transactional(readOnly = true)
    public List<CredentialDto> listCredentials() {
        return credentials.findAllByOrderBySortOrderAscIdAsc().stream()
                .map(c -> new CredentialDto(c.getId(), c.getLabel(), c.getValue(), c.getSortOrder())).toList();
    }
    public CredentialDto saveCredential(Long id, CredentialDto d) {
        Credential c = id == null ? new Credential() : credentials.findById(id).orElseThrow(ContentService::notFound);
        c.setLabel(d.label().strip()); c.setValue(d.value().strip()); c.setSortOrder(order(d.sortOrder()));
        c = credentials.save(c);
        return new CredentialDto(c.getId(), c.getLabel(), c.getValue(), c.getSortOrder());
    }
    public void deleteCredential(Long id) { credentials.deleteById(id); }

    // ---------- team ----------
    @Transactional(readOnly = true)
    public List<TeamDto> listTeam() {
        return team.findAllByOrderBySortOrderAscIdAsc().stream()
                .map(t -> new TeamDto(t.getId(), t.getName(), t.getRole(), t.getSortOrder())).toList();
    }
    public TeamDto saveTeam(Long id, TeamDto d) {
        TeamMember t = id == null ? new TeamMember() : team.findById(id).orElseThrow(ContentService::notFound);
        t.setName(d.name().strip()); t.setRole(d.role().strip()); t.setSortOrder(order(d.sortOrder()));
        t = team.save(t);
        return new TeamDto(t.getId(), t.getName(), t.getRole(), t.getSortOrder());
    }
    public void deleteTeam(Long id) { team.deleteById(id); }

    // ---------- services ----------
    private ServiceDto toDto(ServiceItem s) {
        return new ServiceDto(s.getId(), s.getTitle(), s.getSummary(), s.getDetails(), s.getImage(), s.getSortOrder(), s.isPublished());
    }
    @Transactional(readOnly = true)
    public List<ServiceDto> listServices() { return services.findAllByOrderBySortOrderAscIdAsc().stream().map(this::toDto).toList(); }
    public ServiceDto saveService(Long id, ServiceDto d) {
        ServiceItem s = id == null ? new ServiceItem() : services.findById(id).orElseThrow(ContentService::notFound);
        s.setTitle(d.title().strip()); s.setSummary(clean(d.summary())); s.setDetails(clean(d.details()));
        s.setImage(clean(d.image())); s.setSortOrder(order(d.sortOrder()));
        s.setPublished(d.published() == null || d.published());
        return toDto(services.save(s));
    }
    public void deleteService(Long id) { services.deleteById(id); }

    // ---------- projects ----------
    private ProjectDto toDto(Project p) {
        return new ProjectDto(p.getId(), p.getTitle(), p.getClient(), p.getCategory(), p.getStatus(),
                p.getDescription(), p.getImage(), p.getSortOrder(), p.isPublished());
    }
    @Transactional(readOnly = true)
    public List<ProjectDto> listProjects() { return projects.findAllByOrderBySortOrderAscIdAsc().stream().map(this::toDto).toList(); }
    public ProjectDto saveProject(Long id, ProjectDto d) {
        Project p = id == null ? new Project() : projects.findById(id).orElseThrow(ContentService::notFound);
        p.setTitle(d.title().strip()); p.setClient(clean(d.client())); p.setCategory(d.category()); p.setStatus(d.status());
        p.setDescription(clean(d.description())); p.setImage(clean(d.image())); p.setSortOrder(order(d.sortOrder()));
        p.setPublished(d.published() == null || d.published());
        return toDto(projects.save(p));
    }
    public void deleteProject(Long id) { projects.deleteById(id); }
}
