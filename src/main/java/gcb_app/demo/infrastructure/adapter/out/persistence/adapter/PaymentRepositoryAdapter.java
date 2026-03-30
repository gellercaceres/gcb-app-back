package gcb_app.demo.infrastructure.adapter.out.persistence.adapter;

import gcb_app.demo.domain.model.Payment;
import gcb_app.demo.infrastructure.adapter.out.persistence.GenericRepositoryAdapter;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.PaymentEntity;
import gcb_app.demo.infrastructure.adapter.out.persistence.mapper.PaymentMapper;
import gcb_app.demo.infrastructure.adapter.out.persistence.repository.PaymentJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class PaymentRepositoryAdapter extends GenericRepositoryAdapter<Payment, PaymentEntity, Long> {

    public PaymentRepositoryAdapter(PaymentJpaRepository repository, PaymentMapper mapper) {
        super(repository, mapper);
    }
}

