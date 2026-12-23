package com.lawlayui.inventory.sales.application.port.out;

import java.util.List;
import java.util.Optional;

import com.lawlayui.inventory.sales.domain.SalesOrderItem;

public interface SalesOrderItemRepository {
    Optional<SalesOrderItem> findById(String id);
    List<SalesOrderItem> findAll(int page, int size, String sortBy, String direction);

    SalesOrderItem save(SalesOrderItem salesOrderItem);
    void deleteById(String id);
}
