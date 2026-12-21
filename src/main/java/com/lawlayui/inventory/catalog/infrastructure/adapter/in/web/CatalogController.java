package com.lawlayui.inventory.catalog.infrastructure.adapter.in.web;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lawlayui.inventory.catalog.application.port.in.CreateRecipeUseCase;
import com.lawlayui.inventory.catalog.application.port.in.CreateSellableProductDirectItemUseCase;
import com.lawlayui.inventory.catalog.application.port.in.CreateSellableProductRecipeUseCase;
import com.lawlayui.inventory.catalog.application.port.in.GetAllProductUseCase;
import com.lawlayui.inventory.catalog.application.port.in.RecipeResult;
import com.lawlayui.inventory.catalog.application.port.in.SellableProductResult;
import com.lawlayui.inventory.catalog.infrastructure.adapter.in.web.request.CreateRecipeRequest;
import com.lawlayui.inventory.catalog.infrastructure.adapter.in.web.request.CreateSellableProductDirectItemRequest;
import com.lawlayui.inventory.catalog.infrastructure.adapter.in.web.request.CreateSellableProductRecipeRequest;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/v1/products")
@AllArgsConstructor
public class CatalogController {
    private CreateSellableProductRecipeUseCase createSellableProductRecipeUseCase;
    private CreateSellableProductDirectItemUseCase createSellableProductDirectItemUseCase;
    private CreateRecipeUseCase createRecipeUseCase;
    private GetAllProductUseCase getAllProductUseCase;

    @PutMapping("/{id}/recipe")
    public ResponseEntity<List<RecipeResult>> createRecipeHandler(@RequestBody @Valid List<CreateRecipeRequest> requests, @PathVariable String id) {
        List<RecipeResult> result = createRecipeUseCase.createRecipe(id, requests.stream()
            .map((request) -> {
                return request.toCommand();
            }).toList());
        
        return ResponseEntity.ok(result);
    }
    @PostMapping("/recipe")
    public ResponseEntity<SellableProductResult> createSellableProductRecipeHandler(@RequestBody @Valid CreateSellableProductRecipeRequest request) {
        SellableProductResult sellableProductResult = createSellableProductRecipeUseCase.createSellableProduct(request.toCommand());

        return ResponseEntity.status(HttpStatus.CREATED).body(sellableProductResult);
    }

    @PostMapping("/direct-item")
    public ResponseEntity<SellableProductResult> createSellableProductDirectItemHandler(@RequestBody @Valid CreateSellableProductDirectItemRequest request) {
        SellableProductResult result = createSellableProductDirectItemUseCase.createSellableProduct(request.toCommand());

        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @GetMapping
    public ResponseEntity<List<SellableProductResult>> getAllProductHandler(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size, 
        @RequestParam(defaultValue = "price") String sortBy,
        @RequestParam(defaultValue = "ASC") String direction
    ) {
        List<SellableProductResult> result = getAllProductUseCase.getAllProduct(page, size, sortBy, direction);

        return ResponseEntity.ok(result);
    }
}
