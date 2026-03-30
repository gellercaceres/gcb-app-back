package gcb_app.demo.infrastructure.adapter.out.persistence.adapter;

import gcb_app.demo.domain.model.Subscription;
import gcb_app.demo.infrastructure.adapter.out.persistence.GenericRepositoryAdapter;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.SubscriptionEntity;
import gcb_app.demo.infrastructure.adapter.out.persistence.mapper.SubscriptionMapper;
import gcb_app.demo.infrastructure.adapter.out.persistence.repository.SubscriptionJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class SubscriptionRepositoryAdapter extends GenericRepositoryAdapter<Subscription, SubscriptionEntity, Long> {

    public SubscriptionRepositoryAdapter(SubscriptionJpaRepository repository, SubscriptionMapper mapper) {
        super(repository, mapper);
    }
}

