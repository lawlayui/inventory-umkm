package com.lawlayui.inventory.items.infrastructure.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.lawlayui.inventory.items.application.port.in.AdjustStockUseCase;
import com.lawlayui.inventory.items.application.port.in.CreateItemUseCase;
import com.lawlayui.inventory.items.application.port.in.DeductStockUseCase;
import com.lawlayui.inventory.items.application.port.in.GetAllItemUseCase;
import com.lawlayui.inventory.items.application.port.in.GetItemByIdUseCase;
import com.lawlayui.inventory.items.application.port.in.RecordIncomingStockUseCase;
import com.lawlayui.inventory.items.application.port.in.UpdateReorderPointUseCase;
import com.lawlayui.inventory.items.application.port.out.ItemRepository;
import com.lawlayui.inventory.items.application.services.AdjustStockService;
import com.lawlayui.inventory.items.application.services.CreateItemService;
import com.lawlayui.inventory.items.application.services.DeductStockService;
import com.lawlayui.inventory.items.application.services.GetAllItemService;
import com.lawlayui.inventory.items.application.services.GetItemByIdService;
import com.lawlayui.inventory.items.application.services.RecordIncomingStockService;
import com.lawlayui.inventory.items.application.services.UpdateReorderPointService;

@Configuration
public class ItemBeanConfiguration {
    @Bean
    AdjustStockUseCase adjustStockUseCase(ItemRepository itemRepository) {
        return new AdjustStockService(itemRepository);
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
    RecordIncomingStockUseCase recordIncomingStockUseCase(ItemRepository itemRepository) {
        return new RecordIncomingStockService(itemRepository);
    }

    @Bean
    UpdateReorderPointUseCase updateReorderPointUseCase(ItemRepository itemRepository) {
        return new UpdateReorderPointService(itemRepository);
    }
}
