package com.lawlayui.inventory.catalog.infrastructure.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.lawlayui.inventory.catalog.application.port.in.CreateRecipeUseCase;
import com.lawlayui.inventory.catalog.application.port.in.CreateSellableProductDirectItemUseCase;
import com.lawlayui.inventory.catalog.application.port.in.CreateSellableProductRecipeUseCase;
import com.lawlayui.inventory.catalog.application.port.in.GetAllProductUseCase;
import com.lawlayui.inventory.catalog.application.port.out.ItemQueryRepository;
import com.lawlayui.inventory.catalog.application.port.out.RecipeRepository;
import com.lawlayui.inventory.catalog.application.port.out.SellableProductRepository;
import com.lawlayui.inventory.catalog.application.service.CreateRecipeService;
import com.lawlayui.inventory.catalog.application.service.CreateSellableProductDirectItemService;
import com.lawlayui.inventory.catalog.application.service.CreateSellableProductRecipeService;
import com.lawlayui.inventory.catalog.application.service.GetAllProductService;
import com.lawlayui.inventory.catalog.infrastructure.transaction.decorator.TransactionalRecipeDecorator;

@Configuration
public class CatalogBeanConfiguration {
    @Bean
    CreateSellableProductRecipeUseCase createSellableProductUseCase(SellableProductRepository sellableProductRepository, ItemQueryRepository itemQueryRepository) {
        return new CreateSellableProductRecipeService(sellableProductRepository);
    }

    @Bean
    CreateSellableProductDirectItemUseCase createSellableProductDirectItemUseCase(SellableProductRepository sellableProductRepository, ItemQueryRepository itemQueryRepository) {
        return new CreateSellableProductDirectItemService(sellableProductRepository, itemQueryRepository);
    }

    @Bean
    CreateRecipeUseCase createRecipeUseCase(SellableProductRepository sellableProductRepository, ItemQueryRepository itemQueryRepository, RecipeRepository recipeRepository) {
        return new TransactionalRecipeDecorator(new CreateRecipeService(sellableProductRepository, itemQueryRepository, recipeRepository));
    }

    @Bean
    GetAllProductUseCase getAllProductUseCase(SellableProductRepository sellableProductRepository) {
        return new GetAllProductService(sellableProductRepository);
    }
}
