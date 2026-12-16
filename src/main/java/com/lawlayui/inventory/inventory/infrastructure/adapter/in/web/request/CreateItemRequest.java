package com.lawlayui.inventory.inventory.infrastructure.adapter.in.web.request;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CreateItemRequest(
    @NotNull
    @NotBlank
    @Size(max = 64)
    String sku,

    @NotNull
    @NotBlank
    @Size(max = 150)
    String name,

    @NotNull
    @NotBlank
    @Size(max = 32)
    String unit,

    @NotNull
    @Positive
    BigDecimal reorder_point,

    @NotNull
    @Positive
    BigDecimal intial_stock

) {}
