package com.lawlayui.inventory.sales.application.port.out;

import java.util.List;
import java.util.Optional;

import com.lawlayui.inventory.sales.domain.SalesOrder;

public interface SalesOrderRepository {
    Optional<SalesOrder> findById(String id);
    List<SalesOrder> findAll(int page, int size, String sortBy, String direction);

    SalesOrder save(SalesOrder salesOrder);
    void deleteById(String id);
}
