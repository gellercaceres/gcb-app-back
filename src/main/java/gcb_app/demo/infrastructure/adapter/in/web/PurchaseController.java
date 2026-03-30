package gcb_app.demo.infrastructure.adapter.in.web;

import gcb_app.demo.application.service.PurchaseService;
import gcb_app.demo.domain.model.Purchase;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/purchases")
public class PurchaseController extends GenericCrudController<Purchase, Long> {

    public PurchaseController(PurchaseService service) {
        super(service);
    }
}

