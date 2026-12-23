package com.lawlayui.inventory.sales.application.port.in;

import java.util.List;

public record CreateSalesOrderCommand(
    String orderNumber,
    List<CreateSalesOrderItemCommand> items
) {}
