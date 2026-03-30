package gcb_app.demo.infrastructure.adapter.out.persistence.adapter;

import gcb_app.demo.domain.model.Supplier;
import gcb_app.demo.infrastructure.adapter.out.persistence.GenericRepositoryAdapter;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.SupplierEntity;
import gcb_app.demo.infrastructure.adapter.out.persistence.mapper.SupplierMapper;
import gcb_app.demo.infrastructure.adapter.out.persistence.repository.SupplierJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class SupplierRepositoryAdapter extends GenericRepositoryAdapter<Supplier, SupplierEntity, Long> {

    public SupplierRepositoryAdapter(SupplierJpaRepository repository, SupplierMapper mapper) {
        super(repository, mapper);
    }
}

