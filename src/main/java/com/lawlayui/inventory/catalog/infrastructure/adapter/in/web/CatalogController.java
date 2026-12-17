package com.lawlayui.inventory.catalog.infrastructure.adapter.in.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lawlayui.inventory.catalog.application.port.in.CreateSellableProductUseCase;
import com.lawlayui.inventory.catalog.application.port.in.SellableProductResult;
import com.lawlayui.inventory.catalog.infrastructure.adapter.in.web.request.CreateSellableProductRequest;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/v1/products")
@AllArgsConstructor
public class CatalogController {
    private CreateSellableProductUseCase createSellableProductUseCase;

    @PostMapping
    public ResponseEntity<SellableProductResult> createSellableProductHandler(@RequestBody @Valid CreateSellableProductRequest request) {
        SellableProductResult sellableProductResult = createSellableProductUseCase.createSellableProduct(request.toCommand());

        return ResponseEntity.status(HttpStatus.CREATED).body(sellableProductResult);
    }
}
