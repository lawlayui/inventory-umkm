package com.lawlayui.inventory.inventory.infrastructure.adapter.in.web.request;

import java.math.BigDecimal;

import com.lawlayui.inventory.inventory.application.port.in.StockAdjustmentCommand;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record StockAdjusmentRequest(
    @NotNull
    @NotBlank
    String itemId,
    
    @NotNull
    @Positive
    BigDecimal countedStock,

    @NotNull
    @NotBlank
    String referenceType,

    @NotNull
    @NotBlank
    String referenceId,

    @NotNull
    @NotBlank
    String note
) {
    public StockAdjustmentCommand toCommand() {
        return new StockAdjustmentCommand(
            this.itemId,
            this.countedStock,
            this.referenceType,
            this.referenceId,
            this.note
        );
    }
}
