package gcb_app.demo.infrastructure.adapter.out.persistence.mapper;

import gcb_app.demo.domain.model.Store;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.StoreEntity;
import org.springframework.stereotype.Component;

@Component
public class StoreMapper implements DomainMapper<Store, StoreEntity> {

    @Override
    public Store toDomain(StoreEntity entity) {
        if (entity == null) {
            return null;
        }
        Store model = new Store();
        model.setId(entity.getId());
        model.setName(entity.getName());
        model.setRuc(entity.getRuc());
        model.setPhone(entity.getPhone());
        model.setEmail(entity.getEmail());
        model.setAddress(entity.getAddress());
        model.setPlan(entity.getPlan());
        model.setStatus(entity.getStatus());
        model.setCreatedAt(entity.getCreatedAt());
        model.setUpdatedAt(entity.getUpdatedAt());
        return model;
    }

    @Override
    public StoreEntity toEntity(Store domain) {
        if (domain == null) {
            return null;
        }
        StoreEntity entity = new StoreEntity();
        entity.setId(domain.getId());
        entity.setName(domain.getName());
        entity.setRuc(domain.getRuc());
        entity.setPhone(domain.getPhone());
        entity.setEmail(domain.getEmail());
        entity.setAddress(domain.getAddress());
        entity.setPlan(domain.getPlan());
        entity.setStatus(domain.getStatus());
        entity.setCreatedAt(domain.getCreatedAt());
        entity.setUpdatedAt(domain.getUpdatedAt());
        return entity;
    }
}

