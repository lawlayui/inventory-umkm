package com.lawlayui.inventory.catalog.infrastructure.adapter.out.persistence;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RecipeJpaEntityRepository extends JpaRepository<RecipeJpaEntity, String> {
    List<RecipeJpaEntity> findBySellableProductJpaEntity_Id(String sellableProductJpaEntityId);
}
