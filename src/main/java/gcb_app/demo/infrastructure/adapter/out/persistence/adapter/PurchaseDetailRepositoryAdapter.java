package gcb_app.demo.infrastructure.adapter.out.persistence.adapter;

import gcb_app.demo.domain.model.PurchaseDetail;
import gcb_app.demo.infrastructure.adapter.out.persistence.GenericRepositoryAdapter;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.PurchaseDetailEntity;
import gcb_app.demo.infrastructure.adapter.out.persistence.mapper.PurchaseDetailMapper;
import gcb_app.demo.infrastructure.adapter.out.persistence.repository.PurchaseDetailJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class PurchaseDetailRepositoryAdapter extends GenericRepositoryAdapter<PurchaseDetail, PurchaseDetailEntity, Long> {

    public PurchaseDetailRepositoryAdapter(PurchaseDetailJpaRepository repository, PurchaseDetailMapper mapper) {
        super(repository, mapper);
    }
}

