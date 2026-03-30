package gcb_app.demo.infrastructure.adapter.out.persistence.adapter;

import gcb_app.demo.domain.model.SaleDetail;
import gcb_app.demo.infrastructure.adapter.out.persistence.GenericRepositoryAdapter;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.SaleDetailEntity;
import gcb_app.demo.infrastructure.adapter.out.persistence.mapper.SaleDetailMapper;
import gcb_app.demo.infrastructure.adapter.out.persistence.repository.SaleDetailJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class SaleDetailRepositoryAdapter extends GenericRepositoryAdapter<SaleDetail, SaleDetailEntity, Long> {

    public SaleDetailRepositoryAdapter(SaleDetailJpaRepository repository, SaleDetailMapper mapper) {
        super(repository, mapper);
    }
}

