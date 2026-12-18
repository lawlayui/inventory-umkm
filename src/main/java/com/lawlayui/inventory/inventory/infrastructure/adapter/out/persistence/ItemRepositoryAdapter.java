package com.lawlayui.inventory.inventory.infrastructure.adapter.out.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.lawlayui.inventory.inventory.application.port.out.ItemRepository;
import com.lawlayui.inventory.inventory.domain.Item;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class ItemRepositoryAdapter implements ItemRepository{
    private ItemJpaEntityRepository itemJpaEntityRepository;

    @Override
    public void deleteById(String id) {
        itemJpaEntityRepository.deleteById(id);
    }

    @Override
    public Boolean existsById(String id) {
        return itemJpaEntityRepository.existsById(id);
    }

    @Override
    public List<Item> findAll(int page, int size, String sortBy, String direction) {
        Sort.Direction sortDirection = Sort.Direction.fromString(direction);
        Sort sort = Sort.by(sortDirection, sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);

        List<ItemJpaEntity> itemJpaEntities = itemJpaEntityRepository.findAll(pageable).getContent();

        return itemJpaEntities.stream()
            .map((item) -> {
                return Item.reconstitute(
                    item.getId(),
                    item.getSku(),
                    item.getName(),
                    item.getUnit(),
                    item.getReorderPoint(),
                    item.getCurrentStock(),
                    item.getUpdatedAt()
                );
            })
            .toList();
    }

    @Override
    public Optional<Item> findById(String id) {
        Optional<ItemJpaEntity> itemJpaEntity = itemJpaEntityRepository.findById(id);

        return itemJpaEntity.map((item) -> {
            return Item.reconstitute(
                item.getId(),
                item.getSku(),
                item.getName(),
                item.getUnit(),
                item.getReorderPoint(),
                item.getCurrentStock(),
                item.getUpdatedAt()
            );
        });
    }

    @Override
    public Optional<Item> findBySku(String sku) {
        Optional<ItemJpaEntity> itemJpaEntity = itemJpaEntityRepository.findBySku(sku);

        return itemJpaEntity.map((item) -> {
            return Item.reconstitute(
                item.getId(),
                item.getSku(),
                item.getName(),
                item.getUnit(),
                item.getReorderPoint(),
                item.getCurrentStock(),
                item.getUpdatedAt()
            );
        });
    }

    @Override
    public Item save(Item item) {
        ItemJpaEntity itemJpaEntity = new ItemJpaEntity(
            item.getId(),
            item.getSku(),
            item.getName(),
            item.getUnit(),
            item.getReorderPoint(),
            item.getCurrentStock(),
            item.getUpdatedAt()
        );

        itemJpaEntityRepository.save(itemJpaEntity);

        return item;
    }
}
