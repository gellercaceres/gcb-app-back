package gcb_app.demo.infrastructure.adapter.in.web;

import gcb_app.demo.application.service.InventoryMovementService;
import gcb_app.demo.domain.model.InventoryMovement;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inventory_movements")
public class InventoryMovementController extends GenericCrudController<InventoryMovement, Long> {

    public InventoryMovementController(InventoryMovementService service) {
        super(service);
    }
}

