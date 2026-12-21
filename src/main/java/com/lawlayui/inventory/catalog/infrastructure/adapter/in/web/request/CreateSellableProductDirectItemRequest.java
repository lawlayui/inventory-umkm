package com.lawlayui.inventory.catalog.infrastructure.adapter.in.web.request;

import java.math.BigDecimal;

import com.lawlayui.inventory.catalog.application.port.in.CreateSellableProductDirectItemCommand;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateSellableProductDirectItemRequest(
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
    String directItem,

    @NotNull
    Boolean isActive
) {
    public CreateSellableProductDirectItemCommand toCommand() {
        return new CreateSellableProductDirectItemCommand(
            sku,
            name,
            price,
            directItem,
            isActive
        );
    }
}
