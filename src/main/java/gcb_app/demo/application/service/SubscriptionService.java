package gcb_app.demo.application.service;

import gcb_app.demo.domain.model.Subscription;
import gcb_app.demo.infrastructure.adapter.out.persistence.adapter.SubscriptionRepositoryAdapter;
import org.springframework.stereotype.Service;

@Service
public class SubscriptionService extends GenericCrudService<Subscription, Long> {

    public SubscriptionService(SubscriptionRepositoryAdapter repositoryAdapter) {
        super(repositoryAdapter);
    }
}

