package com.beitu.beitu_backend.repository;

import com.beitu.beitu_backend.model.ServiceItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ServiceItemRepository extends JpaRepository<ServiceItem, Long> {
    List<ServiceItem> findAllByOrderBySortOrderAscIdAsc();
    List<ServiceItem> findByPublishedTrueOrderBySortOrderAscIdAsc();
}
