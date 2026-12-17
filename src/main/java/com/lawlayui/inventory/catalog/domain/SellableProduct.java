package com.lawlayui.inventory.catalog.domain;

import java.math.BigDecimal;
import java.util.UUID;


public class SellableProduct {
    public enum FulfillmentType {
        DIRECT_ITEM,
        RECIPE
    }

    private String id;
    private String sku;
    private String name;
    private BigDecimal price;
    private FulfillmentType fulfillmentType;
    private String directItemId;
    private Boolean isActive;

    private SellableProduct(
        String id,
        String sku,
        String name,
        BigDecimal price,
        FulfillmentType fulfillmentType,
        String directItemId,
        Boolean isActive
    ) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id must not be null or blank");
        }
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("sku must not be null or blank");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be null or blank");
        }
        if (price == null) {
            throw new IllegalArgumentException("price cannot be null");
        }
        if (price.signum() < 0) {
            throw new IllegalArgumentException("price cannot be negative");
        }
        if (isActive == null) {
            throw new IllegalArgumentException("is active cannot be null");
        }

        this.id = id;
        this.sku = sku;
        this.name = name;
        this.price = price;
        this.fulfillmentType = fulfillmentType;
        this.directItemId = directItemId;
        this.isActive = isActive;
    }

    public static SellableProduct create(
        String sku,
        String name,
        BigDecimal price,
        FulfillmentType fulfillmentType,
        String directItemId,
        Boolean isActive
    ) {
        if (fulfillmentType == FulfillmentType.DIRECT_ITEM) {
            directItemId = null;
        }
        return new SellableProduct(
            UUID.randomUUID().toString(),
            sku,
            name,
            price,
            fulfillmentType,
            directItemId,
            isActive
        );
    }

    public static SellableProduct reconstitute(
        String id,
        String sku,
        String name,
        BigDecimal price,
        FulfillmentType fulfillmentType,
        String directItemId,
        Boolean isActive
    ) {
        return new SellableProduct(
            id,
            sku,
            name,
            price,
            fulfillmentType,
            directItemId,
            isActive
        );
    }

    public String getId() {return id;}
    public String getSku() {return sku;}
    public String getName() {return name;}
    public BigDecimal getPrice() {return price;}
    public String getFulfillmentType() {return fulfillmentType.name();}
    public String getDirectItemId() {return directItemId;}
    public Boolean isActive() {return isActive;}
}
