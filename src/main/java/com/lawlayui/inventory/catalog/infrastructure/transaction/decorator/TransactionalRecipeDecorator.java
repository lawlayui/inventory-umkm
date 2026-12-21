package com.lawlayui.inventory.catalog.infrastructure.transaction.decorator;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lawlayui.inventory.catalog.application.port.in.CreateRecipeCommand;
import com.lawlayui.inventory.catalog.application.port.in.CreateRecipeUseCase;
import com.lawlayui.inventory.catalog.application.port.in.RecipeResult;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class TransactionalRecipeDecorator implements CreateRecipeUseCase{
    private CreateRecipeUseCase delegate;

    @Override
    @Transactional
    public List<RecipeResult> createRecipe(String productId, List<CreateRecipeCommand> commands) {
        return delegate.createRecipe(productId, commands);
    }
}
