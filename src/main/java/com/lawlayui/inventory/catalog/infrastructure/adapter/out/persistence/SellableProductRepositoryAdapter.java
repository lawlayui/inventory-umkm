package com.lawlayui.inventory.catalog.infrastructure.adapter.out.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.lawlayui.inventory.catalog.application.port.out.SellableProductRepository;
import com.lawlayui.inventory.catalog.domain.SellableProduct;
import com.lawlayui.inventory.catalog.domain.SellableProduct.FulfillmentType;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class SellableProductRepositoryAdapter implements SellableProductRepository{
    private SellableProductJpaEntityRepository sellableProductJpaEntityRepository;

    @Override
    public Optional<SellableProduct> findById(String id) {
        Optional<SellableProductJpaEntity> sellableProductJpaEntity = sellableProductJpaEntityRepository.findById(id);

        return sellableProductJpaEntity.map((sellableProduct) -> {
            return SellableProduct.reconstitute(
                sellableProduct.getId(),
                sellableProduct.getSku(),
                sellableProduct.getName(),
                sellableProduct.getPrice(),
                sellableProduct.getFulfillmentType().name() == "RECIPE" ? FulfillmentType.RECIPE : FulfillmentType.DIRECT_ITEM,
                sellableProduct.getDirectItemId(),
                sellableProduct.getIsActive()
            );
        });
    }

    @Override
    public List<SellableProduct> findAll(int page, int size, String sortBy, String direction) {
        Sort.Direction sortDirection = Sort.Direction.fromString(direction);
        Sort sort = Sort.by(sortDirection, sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);

        List<SellableProductJpaEntity> sellableProductJpaEntities = sellableProductJpaEntityRepository.findAll(pageable).getContent();

        return sellableProductJpaEntities.stream()
            .map((sellableProduct) -> {
                return SellableProduct.reconstitute(
                    sellableProduct.getId(),
                    sellableProduct.getSku(),
                    sellableProduct.getName(),
                    sellableProduct.getPrice(),
                    sellableProduct.getFulfillmentType().name() == "RECIPE" ? FulfillmentType.RECIPE : FulfillmentType.DIRECT_ITEM,
                    sellableProduct.getDirectItemId(),
                    sellableProduct.getIsActive()
                );
            })
            .toList();
    }

    @Override
    public SellableProduct save(SellableProduct sellableProduct) {
        SellableProductJpaEntity sellableProductJpaEntity = new SellableProductJpaEntity(
            sellableProduct.getId(),
            sellableProduct.getSku(),
            sellableProduct.getName(),
            sellableProduct.getPrice(),
            sellableProduct.getFulfillmentType() == "RECIPE" ? SellableProductJpaEntity.FulfillmentType.RECIPE : SellableProductJpaEntity.FulfillmentType.DIRECT_ITEM,
            sellableProduct.getDirectItemId(),
            sellableProduct.isActive()
        );

        sellableProductJpaEntityRepository.save(sellableProductJpaEntity);

        return sellableProduct;
    }

    @Override
    public void deleteById(String id) {
        sellableProductJpaEntityRepository.deleteById(id);
    }
}
