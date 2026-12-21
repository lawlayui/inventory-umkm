package com.lawlayui.inventory.catalog.application.service;

import com.lawlayui.inventory.catalog.application.port.in.CreateSellableProductRecipeCommand;
import com.lawlayui.inventory.catalog.application.port.in.CreateSellableProductRecipeUseCase;
import com.lawlayui.inventory.catalog.application.port.in.SellableProductResult;
import com.lawlayui.inventory.catalog.application.port.out.SellableProductRepository;
import com.lawlayui.inventory.catalog.domain.SellableProduct;
import com.lawlayui.inventory.catalog.domain.SellableProduct.FulfillmentType;

public class CreateSellableProductRecipeService implements CreateSellableProductRecipeUseCase{
    private SellableProductRepository sellableProductRepository;

    public CreateSellableProductRecipeService(SellableProductRepository sellableProductRepository) {
        this.sellableProductRepository = sellableProductRepository;
    }

    @Override
    public SellableProductResult createSellableProduct(CreateSellableProductRecipeCommand command) {
        SellableProduct sellableProduct = SellableProduct.create(
            command.sku(),
            command.name(),
            command.price(),
            FulfillmentType.RECIPE,
            null,
            command.isActive()
        );

        sellableProductRepository.save(sellableProduct);

        return new SellableProductResult(
            sellableProduct.getId(),
            sellableProduct.getSku(),
            sellableProduct.getName(),
            sellableProduct.getPrice(),
            sellableProduct.getFulfillmentType(),
            sellableProduct.getDirectItemId(),
            sellableProduct.isActive()
        );
    };
}
