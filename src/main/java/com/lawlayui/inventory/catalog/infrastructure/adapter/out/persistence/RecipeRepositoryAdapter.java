package com.lawlayui.inventory.catalog.infrastructure.adapter.out.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.lawlayui.inventory.catalog.application.port.out.RecipeRepository;
import com.lawlayui.inventory.catalog.domain.Recipe;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class RecipeRepositoryAdapter implements RecipeRepository{
    private RecipeJpaEntityRepository recipeJpaEntityRepository;
    private SellableProductJpaEntityRepository sellableProductJpaEntityRepository;

    @Override
    public void deleteById(String id) {
        recipeJpaEntityRepository.deleteById(id);
    }

    @Override
    public List<Recipe> findAll(int page, int size, String sortBy, String direction) {
        Sort.Direction sortDirection = Sort.Direction.fromString(direction);
        Sort sort = Sort.by(sortDirection, sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);

        return recipeJpaEntityRepository.findAll(pageable).stream()
            .map((recipeJpaEntity) -> {
                return Recipe.reconstitute(
                    recipeJpaEntity.getId(),
                    recipeJpaEntity.getSellableProductJpaEntity().getId(),
                    recipeJpaEntity.getItemId(),
                    recipeJpaEntity.getQuantityPerUnit()
                );
            })
            .toList();
    }

    @Override
    public Optional<Recipe> findById(String id) {
        return recipeJpaEntityRepository.findById(id)
            .map((recipeJpaEntity) -> {
                return Recipe.reconstitute(
                    recipeJpaEntity.getId(),
                    recipeJpaEntity.getSellableProductJpaEntity().getId(),
                    recipeJpaEntity.getItemId(),
                    recipeJpaEntity.getQuantityPerUnit()
                );
            });
    }

    @Override
    public List<Recipe> findByProductId(String id) {
        return recipeJpaEntityRepository.findBySellableProductJpaEntity_Id(id).stream()
            .map((recipeJpaEntity) -> {
                return Recipe.reconstitute(
                    recipeJpaEntity.getId(),
                    recipeJpaEntity.getSellableProductJpaEntity().getId(),
                    recipeJpaEntity.getItemId(),
                    recipeJpaEntity.getQuantityPerUnit()
                );
            })
            .toList();
    }

    @Override
    public Recipe save(Recipe recipe) {
        RecipeJpaEntity recipeJpaEntity = new RecipeJpaEntity(
            recipe.getId(),
            sellableProductJpaEntityRepository.findById(recipe.getProductId()).get(),
            recipe.getItemId(),
            recipe.getQuantityPerUnit()
        );

        recipeJpaEntityRepository.save(recipeJpaEntity);

        return recipe;
    }


}
