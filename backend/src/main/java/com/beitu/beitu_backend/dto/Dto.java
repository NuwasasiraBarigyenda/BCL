package com.beitu.beitu_backend.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.List;

/** All request/response shapes in one place. Every input is validated with Bean Validation. */
public final class Dto {
    private Dto() {}

    /** Allow-list for image paths: only our own /images or /media files, never external or script URLs. */
    public static final String IMAGE_RE = "^$|^/(images|media)/[A-Za-z0-9._-]{1,100}$";

    public record CompanyDto(
            @NotBlank @Size(max = 150) String name, @Size(max = 200) String tagline,
            @Size(max = 60) String established, @Size(max = 250) String address,
            @Size(max = 100) String poBox, @Size(max = 40) String phone1, @Size(max = 40) String phone2,
            @Email @Size(max = 150) String email, @Size(max = 150) String website,
            @Size(max = 2000) String about, @Size(max = 2000) String mission) {}

    public record CredentialDto(Long id, @NotBlank @Size(max = 120) String label,
                                @NotBlank @Size(max = 150) String value, Integer sortOrder) {}

    public record TeamDto(Long id, @NotBlank @Size(max = 120) String name,
                          @NotBlank @Size(max = 120) String role, Integer sortOrder) {}

    public record ServiceDto(Long id, @NotBlank @Size(max = 120) String title, @Size(max = 300) String summary,
                             @Size(max = 2000) String details, @Pattern(regexp = IMAGE_RE) String image,
                             Integer sortOrder, Boolean published) {}

    public record ProjectDto(Long id, @NotBlank @Size(max = 150) String title, @Size(max = 150) String client,
                             @NotBlank @Pattern(regexp = "civil|design|energy|ict") String category,
                             @NotBlank @Pattern(regexp = "ONGOING|COMPLETED|FEATURED") String status,
                             @Size(max = 2000) String description, @Pattern(regexp = IMAGE_RE) String image,
                             Integer sortOrder, Boolean published) {}

    /** Public contact / quote form. "website" is a honeypot field that real visitors never fill. */
    public record InquiryRequest(
            @NotBlank @Pattern(regexp = "INQUIRY|QUOTE") String kind,
            @NotBlank @Size(max = 120) String name, @Size(max = 150) String organisation,
            @NotBlank @Pattern(regexp = "^[0-9+()\\-\\s]{6,40}$") String phone,
            @NotBlank @Email @Size(max = 150) String email,
            @Size(max = 120) String service, @Size(max = 150) String location,
            @Size(max = 120) String timeline, @Size(max = 150) String subject,
            @NotBlank @Size(min = 5, max = 2000) String message, @Size(max = 100) String website) {}

    public record InquiryDto(Long id, String kind, String name, String organisation, String phone, String email,
                             String service, String location, String timeline, String subject, String message,
                             String status, LocalDateTime createdAt) {}

    public record StatusUpdate(@NotBlank @Pattern(regexp = "NEW|REVIEWED|ARCHIVED") String status) {}

    public record PasswordChange(@NotBlank String current, @NotBlank @Size(min = 12, max = 72) String next) {}

    public record MeDto(String username, boolean mustChange) {}

    public record SiteDto(CompanyDto company, List<CredentialDto> credentials, List<TeamDto> team,
                          List<ServiceDto> services, List<ProjectDto> projects) {}
}
