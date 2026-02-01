package com.localproducesharing.app.repository;

import com.localproducesharing.app.entity.ProduceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProduceRepository extends JpaRepository<ProduceEntity, Long> {

    List<ProduceEntity> findBySellerId(Long sellerId);
}
