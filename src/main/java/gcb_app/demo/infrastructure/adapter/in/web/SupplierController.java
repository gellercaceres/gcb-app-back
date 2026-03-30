package gcb_app.demo.infrastructure.adapter.in.web;

import gcb_app.demo.application.service.SupplierService;
import gcb_app.demo.domain.model.Supplier;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController extends GenericCrudController<Supplier, Long> {

    public SupplierController(SupplierService service) {
        super(service);
    }
}

