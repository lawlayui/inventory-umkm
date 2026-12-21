package com.lawlayui.inventory.inventory.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class Item {
    private String id;
    private String sku;
    private String name;
    private String unit;
    private BigDecimal reorderPoint;
    private BigDecimal currentStock;
    private LocalDateTime updatedAt; 

    public void updateReorderPoint(BigDecimal newReorderPoint) {
        if (newReorderPoint.signum() < 0) {
            throw new IllegalArgumentException("new reorder point cannot be negative");
        }

        this.reorderPoint = newReorderPoint;
        this.updatedAt = LocalDateTime.now();
    }

    public void recordIncomingStock(BigDecimal quantity) {
        if (quantity.signum() < 0) {
            throw new IllegalArgumentException("quantity cannot be negative");
        }

        this.currentStock = this.currentStock.add(quantity);
        this.updatedAt = LocalDateTime.now();
    }

    public void deductStock(BigDecimal quantity) {
        if (quantity.signum() < 0) {
            throw new IllegalArgumentException("quantity cannot be negative");
        }

        if (currentStock.compareTo(quantity) < 0) {
            throw new IllegalArgumentException("quantity cannot exceed current stock");
        }

        this.currentStock.subtract(quantity);
        this.updatedAt = LocalDateTime.now();
    }

    public BigDecimal adjustStockTo(BigDecimal countedStock) {
        if (countedStock.signum() < 0) {
            throw new IllegalArgumentException("counted stock cannot be negative");
        }

        BigDecimal delta = countedStock.subtract(this.currentStock);
        this.currentStock = countedStock;
        this.updatedAt = LocalDateTime.now();

        return delta;
    }

    private Item(
        String id,
        String sku,
        String name,
        String unit,
        BigDecimal reorderPoint,
        BigDecimal currentStock,
        LocalDateTime updatedAt
    ){
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id must not be null or blank");
        }
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("sku must not be null or blank");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be null or blank");
        }
        if (unit == null || unit.isBlank()) {
            throw new IllegalArgumentException("unti must not be null or blank");
        }
        if (reorderPoint == null) {
            throw new IllegalArgumentException("reorder cannot be null");
        }
        if (currentStock == null) {
            throw new IllegalArgumentException("current stock cannot be null");
        }
        if (updatedAt == null) {
            throw new IllegalArgumentException("updated at cannot be null");
        }

        if (reorderPoint.signum() < 0) {
            throw new IllegalArgumentException("reorder point cannot be negative");
        }
        if (currentStock.signum() < 0) {
            throw new IllegalArgumentException("current stock cannot be negative");
        }

        this.id = id;
        this.sku = sku;
        this.name = name;
        this.unit = unit;
        this.reorderPoint = reorderPoint;
        this.currentStock = currentStock;
        this.updatedAt = updatedAt;
    };

    public static Item create(
        String sku,
        String name,
        String unit,
        BigDecimal reorderPoint,
        BigDecimal currentStock
    ) {
        return new Item(
            UUID.randomUUID().toString(),
            sku,
            name,
            unit,
            reorderPoint,
            currentStock,
            LocalDateTime.now()
        );
    }

    public static Item reconstitute(
        String id,
        String sku,
        String name,
        String unit,
        BigDecimal reorderPoint,
        BigDecimal currentStock,
        LocalDateTime updatedAt
    ) {
        return new Item(
            id,
            sku,
            name,
            unit,
            reorderPoint,
            currentStock,
            updatedAt
        );
    }

    public String getId() {return id;}
    public String getSku() {return sku;}
    public String getName() {return name;}
    public String getUnit() {return unit;}
    public BigDecimal getReorderPoint() {return reorderPoint;}
    public BigDecimal getCurrentStock() {return currentStock;}
    public LocalDateTime getUpdatedAt() {return updatedAt;}
}
