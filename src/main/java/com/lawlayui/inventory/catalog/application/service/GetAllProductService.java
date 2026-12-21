package com.lawlayui.inventory.catalog.application.service;

import java.util.List;

import com.lawlayui.inventory.catalog.application.port.in.GetAllProductUseCase;
import com.lawlayui.inventory.catalog.application.port.in.SellableProductResult;
import com.lawlayui.inventory.catalog.application.port.out.SellableProductRepository;

public class GetAllProductService implements GetAllProductUseCase{
    private SellableProductRepository sellableProductRepository;

    public GetAllProductService(SellableProductRepository sellableProductRepository) {
        this.sellableProductRepository = sellableProductRepository;
    }

    @Override
    public List<SellableProductResult> getAllProduct(int page, int size, String sortBy, String direction) {
        return sellableProductRepository.findAll(page, size, sortBy, direction).stream()
            .map((sellableProduct) -> {
                return new SellableProductResult(
                    sellableProduct.getId(),
                    sellableProduct.getSku(),
                    sellableProduct.getName(),
                    sellableProduct.getPrice(),
                    sellableProduct.getFulfillmentType(),
                    sellableProduct.getDirectItemId(),
                    sellableProduct.isActive()
                );
            })
            .toList();
    }
}
