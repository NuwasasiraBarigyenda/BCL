package com.beitu.beitu_backend.repository;

import com.beitu.beitu_backend.model.Credential;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CredentialRepository extends JpaRepository<Credential, Long> {
    List<Credential> findAllByOrderBySortOrderAscIdAsc();
}
