package com.beitu.beitu_backend.repository;

import com.beitu.beitu_backend.model.TeamMember;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TeamMemberRepository extends JpaRepository<TeamMember, Long> {
    List<TeamMember> findAllByOrderBySortOrderAscIdAsc();
}
