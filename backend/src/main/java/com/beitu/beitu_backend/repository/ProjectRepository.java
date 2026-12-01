package com.beitu.beitu_backend.repository;

import com.beitu.beitu_backend.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findAllByOrderBySortOrderAscIdAsc();
    List<Project> findByPublishedTrueOrderBySortOrderAscIdAsc();
}
