package gcb_app.demo.application.service;

import gcb_app.demo.domain.model.PurchaseDetail;
import gcb_app.demo.infrastructure.adapter.out.persistence.adapter.PurchaseDetailRepositoryAdapter;
import org.springframework.stereotype.Service;

@Service
public class PurchaseDetailService extends GenericCrudService<PurchaseDetail, Long> {

    public PurchaseDetailService(PurchaseDetailRepositoryAdapter repositoryAdapter) {
        super(repositoryAdapter);
    }
}

