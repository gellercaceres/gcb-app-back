package gcb_app.demo.infrastructure.adapter.in.web;

import gcb_app.demo.application.service.SubscriptionService;
import gcb_app.demo.domain.model.Subscription;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/subscriptions")
public class SubscriptionController extends GenericCrudController<Subscription, Long> {

    public SubscriptionController(SubscriptionService service) {
        super(service);
    }
}

