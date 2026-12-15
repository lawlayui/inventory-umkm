package com.lawlayui.inventory.items.infrastructure.adapter.in.web;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lawlayui.inventory.items.application.port.in.CreateItemCommand;
import com.lawlayui.inventory.items.application.port.in.CreateItemUseCase;
import com.lawlayui.inventory.items.application.port.in.GetAllItemUseCase;
import com.lawlayui.inventory.items.application.port.in.GetItemByIdUseCase;
import com.lawlayui.inventory.items.application.port.in.ItemDetailResult;
import com.lawlayui.inventory.items.application.port.in.ItemResult;
import com.lawlayui.inventory.items.infrastructure.adapter.in.web.request.CreateItemRequest;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/v1/items")
@AllArgsConstructor
public class ItemController {
    private GetAllItemUseCase getAllItemUseCase;
    private GetItemByIdUseCase getItemByIdUseCase;
    private CreateItemUseCase createItemUseCase;

    @PostMapping
    public ResponseEntity<Map<String, String>> createItemHandler(
        @RequestBody CreateItemRequest createItemRequest
    ) {
        String id = createItemUseCase.createItem(new CreateItemCommand(
            createItemRequest.sku(),
            createItemRequest.name(),
            createItemRequest.unit(),
            createItemRequest.reorder_point(),
            createItemRequest.intial_stock()
        ));

        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("id: ", id));
    }

    @GetMapping("/low-stock")
    public ResponseEntity<List<ItemResult>> getLowStockItemHandler(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size
    ) {
        List<ItemResult> items = getAllItemUseCase.getAllItem(page, size, "currentStock", "ASC");
        
        return ResponseEntity.ok(items);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemDetailResult> getItemByIdHandler(
        @PathVariable String id
    ) {
        ItemDetailResult item = getItemByIdUseCase.getItemById(id);

        return ResponseEntity.ok(item);
    }
}
