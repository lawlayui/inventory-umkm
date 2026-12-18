package com.lawlayui.inventory.catalog.infrastructure.adapter.out.persistence;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "recipe_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RecipeJpaEntity {
    @Id
    @Column(length = 255, nullable = false)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false, unique = true)
    private SellableProductJpaEntity sellableProductJpaEntity;

    @Column(name = "item_id", nullable = false)
    private String itemId;

    @Column(name = "quantity_per_unit", nullable = false)
    private BigDecimal quantityPerUnit;
}
