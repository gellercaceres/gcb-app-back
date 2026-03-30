package gcb_app.demo.application.service;

import gcb_app.demo.domain.model.Purchase;
import gcb_app.demo.infrastructure.adapter.out.persistence.adapter.PurchaseRepositoryAdapter;
import org.springframework.stereotype.Service;

@Service
public class PurchaseService extends GenericCrudService<Purchase, Long> {

    public PurchaseService(PurchaseRepositoryAdapter repositoryAdapter) {
        super(repositoryAdapter);
    }
}

