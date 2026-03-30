package gcb_app.demo.infrastructure.adapter.out.persistence.mapper;

import gcb_app.demo.domain.model.Supplier;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.SupplierEntity;
import org.springframework.stereotype.Component;

@Component
public class SupplierMapper implements DomainMapper<Supplier, SupplierEntity> {

    @Override
    public Supplier toDomain(SupplierEntity entity) {
        if (entity == null) {
            return null;
        }
        Supplier model = new Supplier();
        model.setId(entity.getId());
        model.setStoreId(entity.getStoreId());
        model.setName(entity.getName());
        model.setPhone(entity.getPhone());
        model.setEmail(entity.getEmail());
        model.setAddress(entity.getAddress());
        model.setCreatedAt(entity.getCreatedAt());
        return model;
    }

    @Override
    public SupplierEntity toEntity(Supplier domain) {
        if (domain == null) {
            return null;
        }
        SupplierEntity entity = new SupplierEntity();
        entity.setId(domain.getId());
        entity.setStoreId(domain.getStoreId());
        entity.setName(domain.getName());
        entity.setPhone(domain.getPhone());
        entity.setEmail(domain.getEmail());
        entity.setAddress(domain.getAddress());
        entity.setCreatedAt(domain.getCreatedAt());
        return entity;
    }
}

