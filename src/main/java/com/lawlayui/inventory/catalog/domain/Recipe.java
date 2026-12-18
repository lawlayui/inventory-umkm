package com.lawlayui.inventory.catalog.domain;

import java.math.BigDecimal;
import java.util.UUID;

public class Recipe {
    private String id;
    private String productId;
    private String itemId;
    private BigDecimal quantityPerUnit;

    private Recipe(
        String id,
        String productId, 
        String itemId,
        BigDecimal quantityPerUnit
    ) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id must not be null or blank");
        }
        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("product id must not be null or blank");
        }
        if (itemId == null || itemId.isBlank()) {
            throw new IllegalArgumentException("item id must not be null or blank");
        }
        if (quantityPerUnit == null) {
            throw new IllegalArgumentException("quantity per unit cannot be null");
        }
        if (quantityPerUnit.signum() < 0) {
            throw new IllegalArgumentException("quantity per  unit cannot be negative");
        }

        this.id = id;
        this.productId = productId;
        this.itemId = itemId;
        this.quantityPerUnit = quantityPerUnit;
    }

    public static Recipe create(
        String productId,
        String itemId,
        BigDecimal quantityPerUnit
    ) {
        return new Recipe(
            UUID.randomUUID().toString(),
            productId,
            itemId,
            quantityPerUnit
        );
    }

    public static Recipe reconstitute(
        String id,
        String productId,
        String itemId,
        BigDecimal quantityPerUnit
    ) {
        return new Recipe(
            id,
            productId,
            itemId,
            quantityPerUnit
        );
    }

    public String getId() {return id;}
    public String getProductId() {return productId;}
    public String getItemId() {return itemId;}
    public BigDecimal getQuantityPerUnit() {return quantityPerUnit;}
}
