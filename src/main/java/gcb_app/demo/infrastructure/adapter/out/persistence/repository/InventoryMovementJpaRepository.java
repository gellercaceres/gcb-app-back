package gcb_app.demo.infrastructure.adapter.out.persistence.repository;

import gcb_app.demo.infrastructure.adapter.out.persistence.entity.InventoryMovementEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryMovementJpaRepository extends JpaRepository<InventoryMovementEntity, Long> {
}

