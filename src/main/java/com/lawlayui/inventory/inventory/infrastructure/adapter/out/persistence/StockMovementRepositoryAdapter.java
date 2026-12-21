package com.lawlayui.inventory.inventory.infrastructure.adapter.out.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.lawlayui.inventory.inventory.application.port.out.StockMovementRepository;
import com.lawlayui.inventory.inventory.domain.StockMovement;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class StockMovementRepositoryAdapter implements StockMovementRepository{
    private StockMovementJpaEntityRepository stockMovementJpaEntityRepository;
    private ItemJpaEntityRepository itemJpaEntityRepository;

    @Override
    public void deleteById(String id) {
        stockMovementJpaEntityRepository.deleteById(id);
    }

    @Override
    public List<StockMovement> findAll(int page, int size, String sortBy, String direction) {
        Sort.Direction sDirection = Sort.Direction.fromString(direction);
        Sort sort = Sort.by(sDirection, sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);


        return stockMovementJpaEntityRepository.findAll(pageable).stream()
            .map((stockMovementJpaEntity) -> {
                StockMovement.Type type;
                if (stockMovementJpaEntity.getType().name() == StockMovement.Type.ADJUSTMENT.name()) {
                    type = StockMovement.Type.ADJUSTMENT;
                }else if(stockMovementJpaEntity.getType().name() == StockMovement.Type.IN.name()) {
                    type = StockMovement.Type.IN;
                }else {
                    type = StockMovement.Type.OUT;
                }

                return StockMovement.reconstitute(
                    stockMovementJpaEntity.getId(),
                    stockMovementJpaEntity.getItem().getId(),
                    type,
                    stockMovementJpaEntity.getQuantityDelta(),
                    stockMovementJpaEntity.getReferenceType(),
                    stockMovementJpaEntity.getReferenceId(),
                    stockMovementJpaEntity.getNote(),
                    stockMovementJpaEntity.getCreatedAt()
                );
            })
            .toList();
    }

    @Override
    public Optional<StockMovement> findById(String id) {
        return stockMovementJpaEntityRepository.findById(id)
            .map((stockMovementJpaEntity) -> {
                StockMovement.Type type;
                if (stockMovementJpaEntity.getType().name() == StockMovement.Type.ADJUSTMENT.name()) {
                    type = StockMovement.Type.ADJUSTMENT;
                }else if(stockMovementJpaEntity.getType().name() == StockMovement.Type.IN.name()) {
                    type = StockMovement.Type.IN;
                }else {
                    type = StockMovement.Type.OUT;
                }

                return StockMovement.reconstitute(
                    stockMovementJpaEntity.getId(),
                    stockMovementJpaEntity.getItem().getId(),
                    type,
                    stockMovementJpaEntity.getQuantityDelta(),
                    stockMovementJpaEntity.getReferenceType(),
                    stockMovementJpaEntity.getReferenceId(),
                    stockMovementJpaEntity.getNote(),
                    stockMovementJpaEntity.getCreatedAt()
                );
            });
    }

    @Override
    public List<StockMovement> findByItemId(String itemId, int page, int size, String sortBy, String direction) {
        return null;
    }

    @Override
    public StockMovement save(StockMovement stockMovement) {
        StockMovementJpaEntity.Type type;
        if (stockMovement.getType() == StockMovementJpaEntity.Type.ADJUSTMENT.name()) {
            type = StockMovementJpaEntity.Type.ADJUSTMENT;
        }else if(stockMovement.getType() == StockMovementJpaEntity.Type.IN.name()) {
            type = StockMovementJpaEntity.Type.IN;
        }else {
            type = StockMovementJpaEntity.Type.OUT;
        }

        ItemJpaEntity itemJpaEntity = itemJpaEntityRepository.findById(stockMovement.getItemId()).get();

        StockMovementJpaEntity stockMovementJpaEntity = new StockMovementJpaEntity(
            stockMovement.getId(),
            itemJpaEntity,
            type,
            stockMovement.getQuantityDelta(),
            stockMovement.getReferenceType(),
            stockMovement.getReferenceId(),
            stockMovement.getNote(),
            stockMovement.getCreatedAt()
        );

        stockMovementJpaEntityRepository.save(stockMovementJpaEntity);

        return stockMovement;
    }
    
}
