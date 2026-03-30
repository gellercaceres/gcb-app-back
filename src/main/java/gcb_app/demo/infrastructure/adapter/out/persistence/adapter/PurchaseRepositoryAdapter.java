package gcb_app.demo.infrastructure.adapter.out.persistence.adapter;

import gcb_app.demo.domain.model.Purchase;
import gcb_app.demo.infrastructure.adapter.out.persistence.GenericRepositoryAdapter;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.PurchaseEntity;
import gcb_app.demo.infrastructure.adapter.out.persistence.mapper.PurchaseMapper;
import gcb_app.demo.infrastructure.adapter.out.persistence.repository.PurchaseJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class PurchaseRepositoryAdapter extends GenericRepositoryAdapter<Purchase, PurchaseEntity, Long> {

    public PurchaseRepositoryAdapter(PurchaseJpaRepository repository, PurchaseMapper mapper) {
        super(repository, mapper);
    }
}

