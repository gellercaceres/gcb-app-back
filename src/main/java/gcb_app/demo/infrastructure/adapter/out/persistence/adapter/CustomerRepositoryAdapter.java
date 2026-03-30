package gcb_app.demo.infrastructure.adapter.out.persistence.adapter;

import gcb_app.demo.domain.model.Customer;
import gcb_app.demo.infrastructure.adapter.out.persistence.GenericRepositoryAdapter;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.CustomerEntity;
import gcb_app.demo.infrastructure.adapter.out.persistence.mapper.CustomerMapper;
import gcb_app.demo.infrastructure.adapter.out.persistence.repository.CustomerJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class CustomerRepositoryAdapter extends GenericRepositoryAdapter<Customer, CustomerEntity, Long> {

    public CustomerRepositoryAdapter(CustomerJpaRepository repository, CustomerMapper mapper) {
        super(repository, mapper);
    }
}

