package com.lawlayui.inventory.catalog.infrastructure.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SellableProductJpaEntityRepository extends JpaRepository<SellableProductJpaEntity, String> {}
