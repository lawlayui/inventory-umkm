package com.lawlayui.inventory.catalog.application.port.out;

import java.util.List;
import java.util.Optional;

import com.lawlayui.inventory.catalog.domain.SellableProduct;

public interface SellableProductRepository {
    Optional<SellableProduct> findById(String id);
    List<SellableProduct> findAll(int page, int size, String sortBy, String direction);

    SellableProduct save(SellableProduct sellableProduct);
    void deleteById(String id);
}
