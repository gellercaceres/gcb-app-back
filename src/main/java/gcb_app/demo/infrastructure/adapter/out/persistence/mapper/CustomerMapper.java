package gcb_app.demo.infrastructure.adapter.out.persistence.mapper;

import gcb_app.demo.domain.model.Customer;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.CustomerEntity;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper implements DomainMapper<Customer, CustomerEntity> {

    @Override
    public Customer toDomain(CustomerEntity entity) {
        if (entity == null) {
            return null;
        }
        Customer model = new Customer();
        model.setId(entity.getId());
        model.setStoreId(entity.getStoreId());
        model.setName(entity.getName());
        model.setPhone(entity.getPhone());
        model.setEmail(entity.getEmail());
        model.setDocument(entity.getDocument());
        model.setAddress(entity.getAddress());
        model.setCreatedAt(entity.getCreatedAt());
        model.setUpdatedAt(entity.getUpdatedAt());
        return model;
    }

    @Override
    public CustomerEntity toEntity(Customer domain) {
        if (domain == null) {
            return null;
        }
        CustomerEntity entity = new CustomerEntity();
        entity.setId(domain.getId());
        entity.setStoreId(domain.getStoreId());
        entity.setName(domain.getName());
        entity.setPhone(domain.getPhone());
        entity.setEmail(domain.getEmail());
        entity.setDocument(domain.getDocument());
        entity.setAddress(domain.getAddress());
        entity.setCreatedAt(domain.getCreatedAt());
        entity.setUpdatedAt(domain.getUpdatedAt());
        return entity;
    }
}

