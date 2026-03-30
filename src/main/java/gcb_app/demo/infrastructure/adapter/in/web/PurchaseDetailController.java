package gcb_app.demo.infrastructure.adapter.in.web;

import gcb_app.demo.application.service.PurchaseDetailService;
import gcb_app.demo.domain.model.PurchaseDetail;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/purchase_details")
public class PurchaseDetailController extends GenericCrudController<PurchaseDetail, Long> {

    public PurchaseDetailController(PurchaseDetailService service) {
        super(service);
    }
}

