package com.lawlayui.inventory.inventory.infrastructure.adapter.out.persistence;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StockMovementJpaEntityRepository extends JpaRepository<StockMovementJpaEntity, String>{
    List<StockMovementJpaEntity> findByItem_Id(String itemId);    
}
