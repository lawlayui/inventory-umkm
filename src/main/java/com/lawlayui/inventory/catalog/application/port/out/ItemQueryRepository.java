package com.lawlayui.inventory.catalog.application.port.out;

public interface ItemQueryRepository {
    Boolean existsById(String id);
}
