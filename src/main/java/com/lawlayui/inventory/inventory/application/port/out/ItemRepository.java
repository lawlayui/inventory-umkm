package com.lawlayui.inventory.inventory.application.port.out;

import java.util.List;
import java.util.Optional;

import com.lawlayui.inventory.inventory.domain.Item;

public interface ItemRepository {
    Optional<Item> findById(String id);
    Optional<Item> findBySku(String sku);
    Boolean existsById(String id);
    List<Item> findAll(int page, int size, String sortBy, String direction);

    Item save(Item item);
    void deleteById(String id);
}
