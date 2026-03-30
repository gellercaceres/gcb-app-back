package gcb_app.demo.infrastructure.adapter.in.web;

import gcb_app.demo.application.service.CustomerService;
import gcb_app.demo.domain.model.Customer;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customers")
public class CustomerController extends GenericCrudController<Customer, Long> {

    public CustomerController(CustomerService service) {
        super(service);
    }
}

