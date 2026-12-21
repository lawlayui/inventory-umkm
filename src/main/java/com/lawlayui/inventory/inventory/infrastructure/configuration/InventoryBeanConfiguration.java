package com.lawlayui.inventory.inventory.infrastructure.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.lawlayui.inventory.inventory.application.port.in.StockAdjustmentUseCase;
import com.lawlayui.inventory.inventory.application.port.in.CreateItemUseCase;
import com.lawlayui.inventory.inventory.application.port.in.DeductStockUseCase;
import com.lawlayui.inventory.inventory.application.port.in.GetAllItemUseCase;
import com.lawlayui.inventory.inventory.application.port.in.GetAllStockMovementUseCase;
import com.lawlayui.inventory.inventory.application.port.in.GetItemByIdUseCase;
import com.lawlayui.inventory.inventory.application.port.in.RecordIncomingStockUseCase;
import com.lawlayui.inventory.inventory.application.port.in.UpdateReorderPointUseCase;
import com.lawlayui.inventory.inventory.application.port.out.ItemRepository;
import com.lawlayui.inventory.inventory.application.port.out.StockMovementRepository;
import com.lawlayui.inventory.inventory.application.services.CreateItemService;
import com.lawlayui.inventory.inventory.application.services.DeductStockService;
import com.lawlayui.inventory.inventory.application.services.GetAllItemService;
import com.lawlayui.inventory.inventory.application.services.GetAllStockMovementService;
import com.lawlayui.inventory.inventory.application.services.GetItemByIdService;
import com.lawlayui.inventory.inventory.application.services.RecordIncomingStockService;
import com.lawlayui.inventory.inventory.application.services.StockAdjustmentService;
import com.lawlayui.inventory.inventory.application.services.UpdateReorderPointService;

@Configuration
public class InventoryBeanConfiguration {
    @Bean
    StockAdjustmentUseCase stockAdjustmentUseCase(ItemRepository itemRepository, StockMovementRepository stockMovementRepository) {
        return new StockAdjustmentService(itemRepository, stockMovementRepository);
    }

    @Bean
    CreateItemUseCase createItemUseCase(ItemRepository itemRepository) {
        return new CreateItemService(itemRepository);
    }

    @Bean
    DeductStockUseCase deductStockUseCase(ItemRepository itemRepository) {
        return new DeductStockService(itemRepository);
    }

    @Bean
    GetAllItemUseCase getAllItemUseCase(ItemRepository itemRepository) {
        return new GetAllItemService(itemRepository);
    }

    @Bean
    GetItemByIdUseCase getItemByIdUseCase(ItemRepository itemRepository) {
        return new GetItemByIdService(itemRepository);
    }

    @Bean
    RecordIncomingStockUseCase recordIncomingStockUseCase(ItemRepository itemRepository, StockMovementRepository stockMovementRepository) {
        return new RecordIncomingStockService(itemRepository, stockMovementRepository);
    }

    @Bean
    UpdateReorderPointUseCase updateReorderPointUseCase(ItemRepository itemRepository) {
        return new UpdateReorderPointService(itemRepository);
    }

    @Bean
    GetAllStockMovementUseCase getAllStockMovementUseCase(StockMovementRepository stockMovementRepository) {
        return new GetAllStockMovementService(stockMovementRepository);
    }
}
