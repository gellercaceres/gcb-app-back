package gcb_app.demo.infrastructure.adapter.out.persistence.mapper;

import gcb_app.demo.domain.model.PurchaseDetail;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.PurchaseDetailEntity;
import org.springframework.stereotype.Component;

@Component
public class PurchaseDetailMapper implements DomainMapper<PurchaseDetail, PurchaseDetailEntity> {

    @Override
    public PurchaseDetail toDomain(PurchaseDetailEntity entity) {
        if (entity == null) {
            return null;
        }
        PurchaseDetail model = new PurchaseDetail();
        model.setId(entity.getId());
        model.setPurchaseId(entity.getPurchaseId());
        model.setProductId(entity.getProductId());
        model.setQuantity(entity.getQuantity());
        model.setPrice(entity.getPrice());
        model.setTotal(entity.getTotal());
        model.setCreatedAt(entity.getCreatedAt());
        return model;
    }

    @Override
    public PurchaseDetailEntity toEntity(PurchaseDetail domain) {
        if (domain == null) {
            return null;
        }
        PurchaseDetailEntity entity = new PurchaseDetailEntity();
        entity.setId(domain.getId());
        entity.setPurchaseId(domain.getPurchaseId());
        entity.setProductId(domain.getProductId());
        entity.setQuantity(domain.getQuantity());
        entity.setPrice(domain.getPrice());
        entity.setTotal(domain.getTotal());
        entity.setCreatedAt(domain.getCreatedAt());
        return entity;
    }
}

