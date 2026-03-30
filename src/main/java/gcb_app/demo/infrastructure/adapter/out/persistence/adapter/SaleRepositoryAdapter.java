package gcb_app.demo.infrastructure.adapter.out.persistence.adapter;

import gcb_app.demo.domain.model.Sale;
import gcb_app.demo.infrastructure.adapter.out.persistence.GenericRepositoryAdapter;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.SaleEntity;
import gcb_app.demo.infrastructure.adapter.out.persistence.mapper.SaleMapper;
import gcb_app.demo.infrastructure.adapter.out.persistence.repository.SaleJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class SaleRepositoryAdapter extends GenericRepositoryAdapter<Sale, SaleEntity, Long> {

    public SaleRepositoryAdapter(SaleJpaRepository repository, SaleMapper mapper) {
        super(repository, mapper);
    }
}

