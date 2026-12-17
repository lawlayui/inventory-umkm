package com.lawlayui.inventory.catalog.application.port.in;

public interface CreateSellableProductUseCase {
    SellableProductResult createSellableProduct(CreateSellableProductCommand command);
}
