package com.lawlayui.inventory.inventory.infrastructure.adapter.out.persistence;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "items")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ItemJpaEntity {
    @Id
    @Column(length = 255)
    public String id;

    @Column(length = 64, nullable = false, unique = true)
    public String sku;

    @Column(length = 150, nullable = false)
    public String name;

    @Column(length = 32, nullable = false)
    public String unit;

    @Column(name = "reorder_point", nullable = false)
    public BigDecimal reorderPoint;

    @Column(name = "current_stock", nullable = false)
    public BigDecimal currentStock;

    @Column(name = "updated_at", nullable = false)
    public LocalDateTime updatedAt;
}
