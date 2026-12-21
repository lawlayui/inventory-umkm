package com.lawlayui.inventory.catalog.application.port.in;

public interface CreateSellableProductRecipeUseCase {   
    SellableProductResult createSellableProduct(CreateSellableProductRecipeCommand command);
}
