package com.lawlayui.inventory.catalog.application.port.out;

import java.util.List;
import java.util.Optional;

import com.lawlayui.inventory.catalog.domain.Recipe;

public interface RecipeRepository {
    Optional<Recipe> findById(String id);
    List<Recipe> findAll(int page, int size, String sortBy, String direction);
    List<Recipe> findByProductId(String productId);

    Recipe save(Recipe recipe);
    void deleteById(String id);
}
