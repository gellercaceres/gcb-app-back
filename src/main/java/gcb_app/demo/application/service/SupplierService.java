package gcb_app.demo.application.service;

import gcb_app.demo.domain.model.Supplier;
import gcb_app.demo.infrastructure.adapter.out.persistence.adapter.SupplierRepositoryAdapter;
import org.springframework.stereotype.Service;

@Service
public class SupplierService extends GenericCrudService<Supplier, Long> {

    public SupplierService(SupplierRepositoryAdapter repositoryAdapter) {
        super(repositoryAdapter);
    }
}

