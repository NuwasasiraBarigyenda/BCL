package com.beitu.beitu_backend.repository;

import com.beitu.beitu_backend.model.Inquiry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InquiryRepository extends JpaRepository<Inquiry, Long> {
    List<Inquiry> findAllByOrderByCreatedAtDesc();
    List<Inquiry> findByStatusOrderByCreatedAtDesc(String status);
}
