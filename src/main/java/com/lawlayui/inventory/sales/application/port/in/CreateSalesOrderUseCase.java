package com.lawlayui.inventory.sales.application.port.in;

public interface CreateSalesOrderUseCase {
    SalesOrderResult createSalesOrder(CreateSalesOrderCommand command);
}
