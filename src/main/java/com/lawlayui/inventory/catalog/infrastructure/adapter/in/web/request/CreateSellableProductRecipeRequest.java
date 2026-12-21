package com.lawlayui.inventory.catalog.infrastructure.adapter.in.web.request;

import java.math.BigDecimal;

import com.lawlayui.inventory.catalog.application.port.in.CreateSellableProductRecipeCommand;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateSellableProductRecipeRequest(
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
    Boolean isActive
) {
    public CreateSellableProductRecipeCommand toCommand() {
        return new CreateSellableProductRecipeCommand(
            sku,
            name,
            price,
            isActive
        );
    }
}
