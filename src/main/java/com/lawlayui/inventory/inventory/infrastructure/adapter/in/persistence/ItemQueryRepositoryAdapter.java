package com.lawlayui.inventory.inventory.infrastructure.adapter.in.persistence;

import org.springframework.stereotype.Repository;

import com.lawlayui.inventory.catalog.application.port.out.ItemQueryRepository;
import com.lawlayui.inventory.inventory.application.port.out.ItemRepository;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class ItemQueryRepositoryAdapter implements ItemQueryRepository{
    private ItemRepository itemRepository;

    @Override
    public Boolean existsById(String id) {
        return itemRepository.existsById(id);
    }
}
