package gcb_app.demo.infrastructure.adapter.out.persistence.mapper;

import gcb_app.demo.domain.model.SaleDetail;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.SaleDetailEntity;
import org.springframework.stereotype.Component;

@Component
public class SaleDetailMapper implements DomainMapper<SaleDetail, SaleDetailEntity> {

    @Override
    public SaleDetail toDomain(SaleDetailEntity entity) {
        if (entity == null) {
            return null;
        }
        SaleDetail model = new SaleDetail();
        model.setId(entity.getId());
        model.setSaleId(entity.getSaleId());
        model.setProductId(entity.getProductId());
        model.setQuantity(entity.getQuantity());
        model.setPrice(entity.getPrice());
        model.setTotal(entity.getTotal());
        model.setCreatedAt(entity.getCreatedAt());
        return model;
    }

    @Override
    public SaleDetailEntity toEntity(SaleDetail domain) {
        if (domain == null) {
            return null;
        }
        SaleDetailEntity entity = new SaleDetailEntity();
        entity.setId(domain.getId());
        entity.setSaleId(domain.getSaleId());
        entity.setProductId(domain.getProductId());
        entity.setQuantity(domain.getQuantity());
        entity.setPrice(domain.getPrice());
        entity.setTotal(domain.getTotal());
        entity.setCreatedAt(domain.getCreatedAt());
        return entity;
    }
}

