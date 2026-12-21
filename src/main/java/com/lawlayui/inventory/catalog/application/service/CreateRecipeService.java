package com.lawlayui.inventory.catalog.application.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.lawlayui.inventory.catalog.application.exception.DuplicateItemIdException;
import com.lawlayui.inventory.catalog.application.exception.FulfillmentTypeNotRecipeException;
import com.lawlayui.inventory.catalog.application.exception.ItemNotFoundException;
import com.lawlayui.inventory.catalog.application.exception.SellableProductNotFoundException;
import com.lawlayui.inventory.catalog.application.port.in.CreateRecipeCommand;
import com.lawlayui.inventory.catalog.application.port.in.CreateRecipeUseCase;
import com.lawlayui.inventory.catalog.application.port.in.RecipeResult;
import com.lawlayui.inventory.catalog.application.port.out.ItemQueryRepository;
import com.lawlayui.inventory.catalog.application.port.out.RecipeRepository;
import com.lawlayui.inventory.catalog.application.port.out.SellableProductRepository;
import com.lawlayui.inventory.catalog.domain.Recipe;
import com.lawlayui.inventory.catalog.domain.SellableProduct;

public class CreateRecipeService implements CreateRecipeUseCase{
    private SellableProductRepository sellableProductRepository;
    private ItemQueryRepository itemQueryRepository;
    private RecipeRepository recipeRepository;

    public CreateRecipeService(
        SellableProductRepository sellableProductRepository,
        ItemQueryRepository itemQueryRepository,
        RecipeRepository recipeRepository
    ) {
        this.sellableProductRepository = sellableProductRepository;
        this.itemQueryRepository = itemQueryRepository;
        this.recipeRepository = recipeRepository;
    };

    @Override
    public List<RecipeResult> createRecipe(String productId, List<CreateRecipeCommand> commands) {
        SellableProduct sellableProduct = sellableProductRepository.findById(productId)
            .orElseThrow(() -> new SellableProductNotFoundException("product with id " + productId + " not found"));
        
        if (!sellableProduct.getFulfillmentType().equals("RECIPE")) {
            throw new FulfillmentTypeNotRecipeException("product with id " + productId + " fulfillment type not recipe");
        }

        List<Recipe> recipes = recipeRepository.findByProductId(productId);
        if (!recipes.isEmpty()) {
            recipes.forEach((recipe) -> {
                recipeRepository.deleteById(recipe.getId());
            });
        }
        
        List<RecipeResult> result = new ArrayList<>();
        
        Set<String> processedItemIds = new HashSet<>();

        commands.forEach((command) -> {
            if (!itemQueryRepository.existsById(command.itemId())) {
                throw new ItemNotFoundException("item with id " + command.itemId() + " not found");
            }
 
            if (!processedItemIds.add(command.itemId())) {
                throw new DuplicateItemIdException("duplicate item id " + command.itemId());
            }

            Recipe recipe = Recipe.create(productId, command.itemId(), command.quantityPerUnit());
            
            recipeRepository.save(recipe);
            
            result.add(new RecipeResult(
                recipe.getId(),
                recipe.getProductId(),
                recipe.getItemId(),
                recipe.getQuantityPerUnit()
            ));
        });

        
        return result;
    }
}
