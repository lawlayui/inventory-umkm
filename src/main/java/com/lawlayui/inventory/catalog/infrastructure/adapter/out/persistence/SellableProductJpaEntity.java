package com.lawlayui.inventory.catalog.infrastructure.adapter.out.persistence;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "sellable_produccts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SellableProductJpaEntity {
    public enum FulfillmentType {
        DIRECT_ITEM,
        RECIPE
    }

    @Id
    @Column(length = 255, nullable = false)
    private String id;

    @Column(unique = true, nullable = false, length = 64)
    private String sku;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(name = "fulfillment_type", length = 20)
    @Enumerated(EnumType.STRING)
    private FulfillmentType fulfillmentType;

    @Column(name = "direct_item_id", length = 255)
    private String directItemId;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;
}
