package com.localproducesharing.app.repository;

import com.localproducesharing.app.entity.CreditTransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CreditTransactionRepository
        extends JpaRepository<CreditTransactionEntity, Long> {
}
