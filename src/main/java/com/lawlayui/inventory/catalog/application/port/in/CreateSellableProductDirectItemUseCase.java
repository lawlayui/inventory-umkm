package com.lawlayui.inventory.catalog.application.port.in;

public interface CreateSellableProductDirectItemUseCase {
    SellableProductResult createSellableProduct(CreateSellableProductDirectItemCommand command);
}
