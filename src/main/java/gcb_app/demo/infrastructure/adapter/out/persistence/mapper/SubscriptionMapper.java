package gcb_app.demo.infrastructure.adapter.out.persistence.mapper;

import gcb_app.demo.domain.model.Subscription;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.SubscriptionEntity;
import org.springframework.stereotype.Component;

@Component
public class SubscriptionMapper implements DomainMapper<Subscription, SubscriptionEntity> {

    @Override
    public Subscription toDomain(SubscriptionEntity entity) {
        if (entity == null) {
            return null;
        }
        Subscription model = new Subscription();
        model.setId(entity.getId());
        model.setStoreId(entity.getStoreId());
        model.setPlan(entity.getPlan());
        model.setPrice(entity.getPrice());
        model.setStartDate(entity.getStartDate());
        model.setEndDate(entity.getEndDate());
        model.setStatus(entity.getStatus());
        model.setCreatedAt(entity.getCreatedAt());
        return model;
    }

    @Override
    public SubscriptionEntity toEntity(Subscription domain) {
        if (domain == null) {
            return null;
        }
        SubscriptionEntity entity = new SubscriptionEntity();
        entity.setId(domain.getId());
        entity.setStoreId(domain.getStoreId());
        entity.setPlan(domain.getPlan());
        entity.setPrice(domain.getPrice());
        entity.setStartDate(domain.getStartDate());
        entity.setEndDate(domain.getEndDate());
        entity.setStatus(domain.getStatus());
        entity.setCreatedAt(domain.getCreatedAt());
        return entity;
    }
}

