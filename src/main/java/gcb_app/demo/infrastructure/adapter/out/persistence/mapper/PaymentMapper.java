package gcb_app.demo.infrastructure.adapter.out.persistence.mapper;

import gcb_app.demo.domain.model.Payment;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.PaymentEntity;
import org.springframework.stereotype.Component;

@Component
public class PaymentMapper implements DomainMapper<Payment, PaymentEntity> {

    @Override
    public Payment toDomain(PaymentEntity entity) {
        if (entity == null) {
            return null;
        }
        Payment model = new Payment();
        model.setId(entity.getId());
        model.setStoreId(entity.getStoreId());
        model.setAmount(entity.getAmount());
        model.setPaymentDate(entity.getPaymentDate());
        model.setMethod(entity.getMethod());
        model.setStatus(entity.getStatus());
        model.setCreatedAt(entity.getCreatedAt());
        return model;
    }

    @Override
    public PaymentEntity toEntity(Payment domain) {
        if (domain == null) {
            return null;
        }
        PaymentEntity entity = new PaymentEntity();
        entity.setId(domain.getId());
        entity.setStoreId(domain.getStoreId());
        entity.setAmount(domain.getAmount());
        entity.setPaymentDate(domain.getPaymentDate());
        entity.setMethod(domain.getMethod());
        entity.setStatus(domain.getStatus());
        entity.setCreatedAt(domain.getCreatedAt());
        return entity;
    }
}

