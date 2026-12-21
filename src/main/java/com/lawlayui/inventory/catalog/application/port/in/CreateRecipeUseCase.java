package com.lawlayui.inventory.catalog.application.port.in;

import java.util.List;

public interface CreateRecipeUseCase {
    List<RecipeResult> createRecipe(String productId, List<CreateRecipeCommand> commands);
}
