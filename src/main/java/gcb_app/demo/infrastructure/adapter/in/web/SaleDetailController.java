package gcb_app.demo.infrastructure.adapter.in.web;

import gcb_app.demo.application.service.SaleDetailService;
import gcb_app.demo.domain.model.SaleDetail;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sale_details")
public class SaleDetailController extends GenericCrudController<SaleDetail, Long> {

    public SaleDetailController(SaleDetailService service) {
        super(service);
    }
}

