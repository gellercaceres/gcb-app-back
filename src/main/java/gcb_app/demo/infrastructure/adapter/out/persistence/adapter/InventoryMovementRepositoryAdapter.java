package gcb_app.demo.infrastructure.adapter.out.persistence.adapter;

import gcb_app.demo.domain.model.InventoryMovement;
import gcb_app.demo.infrastructure.adapter.out.persistence.GenericRepositoryAdapter;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.InventoryMovementEntity;
import gcb_app.demo.infrastructure.adapter.out.persistence.mapper.InventoryMovementMapper;
import gcb_app.demo.infrastructure.adapter.out.persistence.repository.InventoryMovementJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class InventoryMovementRepositoryAdapter extends GenericRepositoryAdapter<InventoryMovement, InventoryMovementEntity, Long> {

    public InventoryMovementRepositoryAdapter(InventoryMovementJpaRepository repository, InventoryMovementMapper mapper) {
        super(repository, mapper);
    }
}

