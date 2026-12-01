package com.beitu.beitu_backend.web;

import com.beitu.beitu_backend.dto.Dto.InquiryRequest;
import com.beitu.beitu_backend.dto.Dto.SiteDto;
import com.beitu.beitu_backend.service.ContentService;
import com.beitu.beitu_backend.service.InquiryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/** Everything the public website needs. No login required. */
@RestController
@RequestMapping("/api/public")
public class PublicController {
    private final ContentService content;
    private final InquiryService inquiries;

    public PublicController(ContentService content, InquiryService inquiries) {
        this.content = content; this.inquiries = inquiries;
    }

    @GetMapping("/site")
    public SiteDto site() { return content.site(); }

    @PostMapping("/inquiries")
    public ResponseEntity<Map<String, String>> submit(@Valid @RequestBody InquiryRequest request) {
        // Honeypot: bots fill the hidden "website" field. Pretend success, store nothing.
        if (request.website() == null || request.website().isBlank()) inquiries.submit(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("status", "received"));
    }
}
