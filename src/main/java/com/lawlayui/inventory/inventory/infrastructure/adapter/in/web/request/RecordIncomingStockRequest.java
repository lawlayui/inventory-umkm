package com.lawlayui.inventory.inventory.infrastructure.adapter.in.web.request;

import java.math.BigDecimal;

import com.lawlayui.inventory.inventory.application.port.in.RecordIncomingStockCommand;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record RecordIncomingStockRequest(
    @NotNull
    @NotBlank
    String itemId,

    @NotNull
    @Positive
    BigDecimal quantity,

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
    public RecordIncomingStockCommand toCommand() {
        return new RecordIncomingStockCommand(
            this.itemId,
            this.quantity,
            this.referenceType,
            this.referenceId,
            this.note
        );
    }
}