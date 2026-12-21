package com.lawlayui.inventory.catalog.infrastructure.adapter.in.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.lawlayui.inventory.catalog.application.exception.DuplicateItemIdException;
import com.lawlayui.inventory.catalog.application.exception.FulfillmentTypeNotRecipeException;
import com.lawlayui.inventory.catalog.application.exception.ItemNotFoundException;
import com.lawlayui.inventory.catalog.application.exception.SellableProductNotFoundException;
import com.lawlayui.inventory.exception.response.ErrorResponse;

@RestControllerAdvice
public class CatalogExceptionHandler {
    @ExceptionHandler(FulfillmentTypeNotRecipeException.class)
    public ResponseEntity<ErrorResponse> handleFulfillmentTypeNotRecipe(FulfillmentTypeNotRecipeException ex) {
        return ResponseEntity.status(400).body(new ErrorResponse(400, ex.getMessage()));
    }

    @ExceptionHandler(ItemNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleItemNotFound(ItemNotFoundException ex) {
        return ResponseEntity.status(404).body(new ErrorResponse(404, ex.getMessage()));
    }

    @ExceptionHandler(SellableProductNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleSellableProductNotFound(SellableProductNotFoundException ex) {
        return ResponseEntity.status(404).body(new ErrorResponse(404, ex.getMessage()));
    }

    @ExceptionHandler(DuplicateItemIdException.class)
    public ResponseEntity<ErrorResponse> handleDuplicateItemId(DuplicateItemIdException ex) {
        return ResponseEntity.status(400).body(new ErrorResponse(400, ex.getMessage()));
    }
}
