package com.lawlayui.inventory.inventory.infrastructure.adapter.in.web;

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

import com.lawlayui.inventory.inventory.application.port.in.CreateItemCommand;
import com.lawlayui.inventory.inventory.application.port.in.CreateItemUseCase;
import com.lawlayui.inventory.inventory.application.port.in.GetAllItemUseCase;
import com.lawlayui.inventory.inventory.application.port.in.GetAllStockMovementUseCase;
import com.lawlayui.inventory.inventory.application.port.in.GetItemByIdUseCase;
import com.lawlayui.inventory.inventory.application.port.in.ItemDetailResult;
import com.lawlayui.inventory.inventory.application.port.in.ItemResult;
import com.lawlayui.inventory.inventory.application.port.in.RecordIncomingStockUseCase;
import com.lawlayui.inventory.inventory.application.port.in.StockAdjustmentUseCase;
import com.lawlayui.inventory.inventory.application.port.in.StockMovementResult;
import com.lawlayui.inventory.inventory.infrastructure.adapter.in.web.request.CreateItemRequest;
import com.lawlayui.inventory.inventory.infrastructure.adapter.in.web.request.RecordIncomingStockRequest;
import com.lawlayui.inventory.inventory.infrastructure.adapter.in.web.request.StockAdjusmentRequest;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/v1")
@AllArgsConstructor
public class InventoryController {
    private GetAllItemUseCase getAllItemUseCase;
    private GetItemByIdUseCase getItemByIdUseCase;
    private CreateItemUseCase createItemUseCase;
    private StockAdjustmentUseCase stockAdjustmentUseCase;
    private RecordIncomingStockUseCase recordIncomingStockUseCase;
    private GetAllStockMovementUseCase getAllStockMovementUseCase;

    @PostMapping("/stock-movements/in")
    public ResponseEntity<StockMovementResult> recordIncomingStockHandler(@RequestBody @Valid RecordIncomingStockRequest request) {
        StockMovementResult stockMovementResult = recordIncomingStockUseCase.recordIncomingStock(request.toCommand());

        return ResponseEntity.status(HttpStatus.CREATED).body(stockMovementResult);
    };

    @PostMapping("/stock-movements/adjustment")
    public ResponseEntity<StockMovementResult> stockAdjustmentHandler(@RequestBody @Valid StockAdjusmentRequest request) {
        StockMovementResult stockMovementResult = stockAdjustmentUseCase.adjustStockTo(request.toCommand());

        return ResponseEntity.status(HttpStatus.CREATED).body(stockMovementResult);
    };

    @GetMapping("/stock-movements")
    public ResponseEntity<List<StockMovementResult>> getAllStockMovementHandler(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(defaultValue = "createdAt") String sortBy,
        @RequestParam(defaultValue = "ASC") String direction
    ) {
        List<StockMovementResult> stockMovementResults = getAllStockMovementUseCase.getAllStockMovement(page, size, sortBy, direction);

        return ResponseEntity.ok(stockMovementResults);
    }

    @PostMapping("/items")
    public ResponseEntity<Map<String, String>> createItemHandler(
        @RequestBody @Valid CreateItemRequest createItemRequest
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

    @GetMapping("/items/low-stock")
    public ResponseEntity<List<ItemResult>> getLowStockItemHandler(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size
    ) {
        List<ItemResult> items = getAllItemUseCase.getAllItem(page, size, "currentStock", "ASC");
        
        return ResponseEntity.ok(items);
    }

    @GetMapping("/items/{id}")
    public ResponseEntity<ItemDetailResult> getItemByIdHandler(
        @PathVariable String id
    ) {
        ItemDetailResult item = getItemByIdUseCase.getItemById(id);

        return ResponseEntity.ok(item);
    }
}
