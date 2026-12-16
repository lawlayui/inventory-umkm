package com.lawlayui.inventory.inventory.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class StockMovement {
    public enum Type {
        IN,
        OUT,
        ADJUSTMENT
    }

    private String id;
    private String itemId;
    private Type type;
    private BigDecimal quantityDelta;
    private String referenceType;
    private String referenceId;
    private String note;
    private LocalDateTime createdAt;

    private StockMovement(
        String id,
        String itemId,
        Type type,
        BigDecimal quantityDelta,
        String referenceType,
        String referenceId,
        String note,
        LocalDateTime createdAt
    ) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id must not be null or blank");
        }
        if (itemId == null || itemId.isBlank()) {
            throw new IllegalArgumentException("item id must not be null or blank");
        }
        if (quantityDelta.signum() < 0) {
            throw new IllegalArgumentException("quantity delta cannot be negative");
        }
        if (referenceType == null || referenceType.isBlank()) {
            throw new IllegalArgumentException("reference type must not be null or blank");
        }
        if (referenceId == null || referenceId.isBlank()) {
            throw new IllegalArgumentException("reference id must not be null or blank");
        }
        if (createdAt == null) {
            throw new IllegalArgumentException("created at cannot be null");
        }
        this.id = id;
        this.itemId = itemId;
        this.type = type;
        this.quantityDelta = quantityDelta;
        this.referenceId = referenceId;
        this.note = note;
        this.createdAt = createdAt;
    };

    public static StockMovement create(
        String itemId,
        Type type,
        BigDecimal quantityDelta,
        String referenceType,
        String referenceId,
        String note
    ) {
        return new StockMovement(
            UUID.randomUUID().toString(),
            itemId,
            type,
            quantityDelta,
            referenceType,
            referenceId,
            note,
            LocalDateTime.now()
        );
    }

    public static StockMovement reconstitute(
        String id,
        String itemId,
        Type type,
        BigDecimal quantityDelta,
        String referenceType,
        String referenceId,
        String note,
        LocalDateTime createdAt
    ) {
        return new StockMovement(id, itemId, type, quantityDelta, referenceType, referenceId, note, createdAt);
    } 

    public String getId() {return id;}
    public String getItemId() {return itemId;}
    public String getType() {return type.name();}
    public BigDecimal getQuantityDelta() {return quantityDelta;}
    public String getReferenceType() {return referenceType;}
    public String getReferenceId() {return referenceId;}
    public String getNote() {return note;}
    public LocalDateTime getCreatedAt() {return createdAt;}
}
