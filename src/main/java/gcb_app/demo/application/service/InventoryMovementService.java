package gcb_app.demo.application.service;

import gcb_app.demo.domain.model.InventoryMovement;
import gcb_app.demo.infrastructure.adapter.out.persistence.adapter.InventoryMovementRepositoryAdapter;
import org.springframework.stereotype.Service;

@Service
public class InventoryMovementService extends GenericCrudService<InventoryMovement, Long> {

    public InventoryMovementService(InventoryMovementRepositoryAdapter repositoryAdapter) {
        super(repositoryAdapter);
    }
}

