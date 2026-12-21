package com.lawlayui.inventory.catalog.infrastructure.adapter.in.web.request;

import java.math.BigDecimal;

import com.lawlayui.inventory.catalog.application.port.in.CreateRecipeCommand;

public record CreateRecipeRequest(
    String itemId,
    BigDecimal quantityPerUnit
) {
    public CreateRecipeCommand toCommand() {
        return new CreateRecipeCommand(
            this.itemId,
            this.quantityPerUnit
        );
    }
}
