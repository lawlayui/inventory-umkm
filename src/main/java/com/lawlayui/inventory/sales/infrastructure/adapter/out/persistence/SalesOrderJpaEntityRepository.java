package com.lawlayui.inventory.sales.infrastructure.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SalesOrderJpaEntityRepository extends JpaRepository<SalesOrderJpaEntity, String> {
    
}
