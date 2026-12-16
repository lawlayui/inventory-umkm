package com.lawlayui.inventory.inventory.infrastructure.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;


public interface ItemJpaEntityRepository extends JpaRepository<ItemJpaEntity, String> {
    Optional<ItemJpaEntity> findBySku(String sku);
}
