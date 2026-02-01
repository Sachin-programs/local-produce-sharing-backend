package com.localproducesharing.app.repository;

import com.localproducesharing.app.entity.PurchaseEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PurchaseRepository
        extends JpaRepository<PurchaseEntity, Long> {
}
