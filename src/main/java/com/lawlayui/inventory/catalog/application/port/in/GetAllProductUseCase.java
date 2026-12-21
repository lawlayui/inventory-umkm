package com.lawlayui.inventory.catalog.application.port.in;

import java.util.List;

public interface GetAllProductUseCase {
    List<SellableProductResult> getAllProduct(int page, int size, String sortBy, String direction);
}
