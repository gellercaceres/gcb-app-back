package gcb_app.demo.infrastructure.adapter.out.persistence.mapper;

import gcb_app.demo.domain.model.Sale;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.SaleEntity;
import org.springframework.stereotype.Component;

@Component
public class SaleMapper implements DomainMapper<Sale, SaleEntity> {

    @Override
    public Sale toDomain(SaleEntity entity) {
        if (entity == null) {
            return null;
        }
        Sale model = new Sale();
        model.setId(entity.getId());
        model.setStoreId(entity.getStoreId());
        model.setUserId(entity.getUserId());
        model.setCustomerId(entity.getCustomerId());
        model.setSaleDate(entity.getSaleDate());
        model.setSubtotal(entity.getSubtotal());
        model.setDiscount(entity.getDiscount());
        model.setTotal(entity.getTotal());
        model.setPaymentMethod(entity.getPaymentMethod());
        model.setStatus(entity.getStatus());
        model.setCreatedAt(entity.getCreatedAt());
        model.setUpdatedAt(entity.getUpdatedAt());
        return model;
    }

    @Override
    public SaleEntity toEntity(Sale domain) {
        if (domain == null) {
            return null;
        }
        SaleEntity entity = new SaleEntity();
        entity.setId(domain.getId());
        entity.setStoreId(domain.getStoreId());
        entity.setUserId(domain.getUserId());
        entity.setCustomerId(domain.getCustomerId());
        entity.setSaleDate(domain.getSaleDate());
        entity.setSubtotal(domain.getSubtotal());
        entity.setDiscount(domain.getDiscount());
        entity.setTotal(domain.getTotal());
        entity.setPaymentMethod(domain.getPaymentMethod());
        entity.setStatus(domain.getStatus());
        entity.setCreatedAt(domain.getCreatedAt());
        entity.setUpdatedAt(domain.getUpdatedAt());
        return entity;
    }
}

