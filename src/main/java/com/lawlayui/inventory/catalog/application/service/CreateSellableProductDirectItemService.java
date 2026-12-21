package com.lawlayui.inventory.catalog.application.service;

import com.lawlayui.inventory.catalog.application.exception.ItemNotFoundException;
import com.lawlayui.inventory.catalog.application.port.in.CreateSellableProductDirectItemCommand;
import com.lawlayui.inventory.catalog.application.port.in.CreateSellableProductDirectItemUseCase;
import com.lawlayui.inventory.catalog.application.port.in.SellableProductResult;
import com.lawlayui.inventory.catalog.application.port.out.ItemQueryRepository;
import com.lawlayui.inventory.catalog.application.port.out.SellableProductRepository;
import com.lawlayui.inventory.catalog.domain.SellableProduct;
import com.lawlayui.inventory.catalog.domain.SellableProduct.FulfillmentType;

public class CreateSellableProductDirectItemService implements CreateSellableProductDirectItemUseCase{
    private SellableProductRepository sellableProductRepository;
    private ItemQueryRepository itemQueryRepository;

    public CreateSellableProductDirectItemService(SellableProductRepository sellableProductRepository, ItemQueryRepository itemQueryRepository) {
        this.sellableProductRepository = sellableProductRepository;
        this.itemQueryRepository = itemQueryRepository;
    }

    @Override
    public SellableProductResult createSellableProduct(CreateSellableProductDirectItemCommand command) {
        if (!itemQueryRepository.existsById(command.directItemId())) {
            throw new ItemNotFoundException("item with id " + command.directItemId() + " not found");
        };

        SellableProduct sellableProduct = SellableProduct.create(
            command.sku(),
            command.name(),
            command.price(),
            FulfillmentType.DIRECT_ITEM,
            command.directItemId(),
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
    }
}
