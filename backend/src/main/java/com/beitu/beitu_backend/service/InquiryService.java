package com.beitu.beitu_backend.service;

import com.beitu.beitu_backend.dto.Dto.InquiryDto;
import com.beitu.beitu_backend.dto.Dto.InquiryRequest;
import com.beitu.beitu_backend.model.Inquiry;
import com.beitu.beitu_backend.repository.InquiryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Set;

@Service
@Transactional
public class InquiryService {
    private static final Set<String> STATUSES = Set.of("NEW", "REVIEWED", "ARCHIVED");
    private final InquiryRepository repo;

    public InquiryService(InquiryRepository repo) { this.repo = repo; }

    private static String clean(String v) { return v == null || v.isBlank() ? null : v.strip(); }

    public void submit(InquiryRequest r) {
        Inquiry i = new Inquiry();
        i.setKind(r.kind()); i.setName(r.name().strip()); i.setOrganisation(clean(r.organisation()));
        i.setPhone(r.phone().strip()); i.setEmail(r.email().strip()); i.setServiceName(clean(r.service()));
        i.setLocation(clean(r.location())); i.setTimeline(clean(r.timeline())); i.setSubject(clean(r.subject()));
        i.setMessage(r.message().strip());
        repo.save(i);
    }

    /** status is checked against an allow-list; anything else is ignored (no dynamic query building). */
    @Transactional(readOnly = true)
    public List<InquiryDto> list(String status) {
        List<Inquiry> rows = status != null && STATUSES.contains(status)
                ? repo.findByStatusOrderByCreatedAtDesc(status) : repo.findAllByOrderByCreatedAtDesc();
        return rows.stream().map(this::toDto).toList();
    }

    public InquiryDto setStatus(Long id, String status) {
        Inquiry i = repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        i.setStatus(status);
        return toDto(i);
    }

    public void delete(Long id) { repo.deleteById(id); }

    private InquiryDto toDto(Inquiry i) {
        return new InquiryDto(i.getId(), i.getKind(), i.getName(), i.getOrganisation(), i.getPhone(), i.getEmail(),
                i.getServiceName(), i.getLocation(), i.getTimeline(), i.getSubject(), i.getMessage(), i.getStatus(), i.getCreatedAt());
    }
}
