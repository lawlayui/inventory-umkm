package com.lawlayui.inventory.inventory.application.port.out;

import java.util.List;
import java.util.Optional;

import com.lawlayui.inventory.inventory.domain.StockMovement;

public interface StockMovementRepository {
    Optional<StockMovement> findById(String id);
    List<StockMovement> findByItemId(String itemId, int page, int size, String sortBy, String direction);
    List<StockMovement> findAll(int page, int size, String sortBy, String direction);

    StockMovement save(StockMovement stockMovement);
    void deleteById(String id);
}
