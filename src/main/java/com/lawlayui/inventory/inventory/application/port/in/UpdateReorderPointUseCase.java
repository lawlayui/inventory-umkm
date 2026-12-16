package com.lawlayui.inventory.inventory.application.port.in;

import java.math.BigDecimal;

public interface UpdateReorderPointUseCase {
    void updateReorderPoint(String id, BigDecimal newReorderPoint);
}
