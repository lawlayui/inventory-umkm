package com.lawlayui.inventory.catalog.infrastructure.adapter.in.web.request;

import java.math.BigDecimal;

import com.lawlayui.inventory.catalog.application.port.in.CreateSellableProductCommand;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateSellableProductRequest(
    @NotNull
    @NotBlank
    String sku,

    @NotNull
    @NotBlank
    String name,

    @NotNull
    @Positive
    BigDecimal price,

    @NotNull
    @NotBlank
    String fulfillmentType,


    @NotNull
    @NotBlank
    String directItemId,

    @NotNull
    Boolean isActive
) {
    public CreateSellableProductCommand toCommand() {
        return new CreateSellableProductCommand(
            sku,
            name,
            price,
            fulfillmentType,
            directItemId,
            isActive
        );
    }
}
