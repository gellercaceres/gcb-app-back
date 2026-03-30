package gcb_app.demo.application.service;

import gcb_app.demo.domain.model.Payment;
import gcb_app.demo.infrastructure.adapter.out.persistence.adapter.PaymentRepositoryAdapter;
import org.springframework.stereotype.Service;

@Service
public class PaymentService extends GenericCrudService<Payment, Long> {

    public PaymentService(PaymentRepositoryAdapter repositoryAdapter) {
        super(repositoryAdapter);
    }
}

