package gcb_app.demo.infrastructure.adapter.in.web;

import gcb_app.demo.application.service.PaymentService;
import gcb_app.demo.domain.model.Payment;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
public class PaymentController extends GenericCrudController<Payment, Long> {

    public PaymentController(PaymentService service) {
        super(service);
    }
}

