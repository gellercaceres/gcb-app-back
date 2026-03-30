package gcb_app.demo.infrastructure.adapter.out.persistence.mapper;

import gcb_app.demo.domain.model.Purchase;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.PurchaseEntity;
import org.springframework.stereotype.Component;

@Component
public class PurchaseMapper implements DomainMapper<Purchase, PurchaseEntity> {

    @Override
    public Purchase toDomain(PurchaseEntity entity) {
        if (entity == null) {
            return null;
        }
        Purchase model = new Purchase();
        model.setId(entity.getId());
        model.setStoreId(entity.getStoreId());
        model.setSupplierId(entity.getSupplierId());
        model.setTotal(entity.getTotal());
        model.setPurchaseDate(entity.getPurchaseDate());
        model.setCreatedAt(entity.getCreatedAt());
        return model;
    }

    @Override
    public PurchaseEntity toEntity(Purchase domain) {
        if (domain == null) {
            return null;
        }
        PurchaseEntity entity = new PurchaseEntity();
        entity.setId(domain.getId());
        entity.setStoreId(domain.getStoreId());
        entity.setSupplierId(domain.getSupplierId());
        entity.setTotal(domain.getTotal());
        entity.setPurchaseDate(domain.getPurchaseDate());
        entity.setCreatedAt(domain.getCreatedAt());
        return entity;
    }
}

