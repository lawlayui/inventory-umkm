package com.lawlayui.inventory.catalog.infrastructure.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.lawlayui.inventory.catalog.application.port.in.CreateSellableProductUseCase;
import com.lawlayui.inventory.catalog.application.port.out.ItemQueryRepository;
import com.lawlayui.inventory.catalog.application.port.out.SellableProductRepository;
import com.lawlayui.inventory.catalog.application.service.CreateSellableProductService;

@Configuration
public class CatalogBeanConfiguration {
    @Bean
    CreateSellableProductUseCase createSellableProductUseCase(SellableProductRepository sellableProductRepository, ItemQueryRepository itemQueryRepository) {
        return new CreateSellableProductService(sellableProductRepository, itemQueryRepository);
    }
}
