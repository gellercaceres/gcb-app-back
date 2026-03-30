package gcb_app.demo.application.service;

import gcb_app.demo.domain.model.SaleDetail;
import gcb_app.demo.infrastructure.adapter.out.persistence.adapter.SaleDetailRepositoryAdapter;
import org.springframework.stereotype.Service;

@Service
public class SaleDetailService extends GenericCrudService<SaleDetail, Long> {

    public SaleDetailService(SaleDetailRepositoryAdapter repositoryAdapter) {
        super(repositoryAdapter);
    }
}

