package gcb_app.demo.infrastructure.adapter.out.persistence.mapper;

import gcb_app.demo.domain.model.InventoryMovement;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.InventoryMovementEntity;
import org.springframework.stereotype.Component;

@Component
public class InventoryMovementMapper implements DomainMapper<InventoryMovement, InventoryMovementEntity> {

    @Override
    public InventoryMovement toDomain(InventoryMovementEntity entity) {
        if (entity == null) {
            return null;
        }
        InventoryMovement model = new InventoryMovement();
        model.setId(entity.getId());
        model.setStoreId(entity.getStoreId());
        model.setProductId(entity.getProductId());
        model.setType(entity.getType());
        model.setQuantity(entity.getQuantity());
        model.setReason(entity.getReason());
        model.setCreatedAt(entity.getCreatedAt());
        return model;
    }

    @Override
    public InventoryMovementEntity toEntity(InventoryMovement domain) {
        if (domain == null) {
            return null;
        }
        InventoryMovementEntity entity = new InventoryMovementEntity();
        entity.setId(domain.getId());
        entity.setStoreId(domain.getStoreId());
        entity.setProductId(domain.getProductId());
        entity.setType(domain.getType());
        entity.setQuantity(domain.getQuantity());
        entity.setReason(domain.getReason());
        entity.setCreatedAt(domain.getCreatedAt());
        return entity;
    }
}

