package gcb_app.demo.infrastructure.adapter.out.persistence.adapter;

import gcb_app.demo.domain.model.Store;
import gcb_app.demo.infrastructure.adapter.out.persistence.GenericRepositoryAdapter;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.StoreEntity;
import gcb_app.demo.infrastructure.adapter.out.persistence.mapper.StoreMapper;
import gcb_app.demo.infrastructure.adapter.out.persistence.repository.StoreJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class StoreRepositoryAdapter extends GenericRepositoryAdapter<Store, StoreEntity, Long> {

    public StoreRepositoryAdapter(StoreJpaRepository repository, StoreMapper mapper) {
        super(repository, mapper);
    }
}

