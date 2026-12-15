package com.lawlayui.inventory.items.application.port.in;

import java.util.List;

public interface GetAllItemUseCase {
    public List<ItemResult> getAllItem(int page, int size, String sortBy, String direction);
}
