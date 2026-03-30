package gcb_app.demo.application.service;

import gcb_app.demo.domain.model.Customer;
import gcb_app.demo.infrastructure.adapter.out.persistence.adapter.CustomerRepositoryAdapter;
import gcb_app.demo.infrastructure.security.TenantContext;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService extends GenericCrudService<Customer, Long> {

    public CustomerService(CustomerRepositoryAdapter repositoryAdapter) {
        super(repositoryAdapter);
    }

    @Override
    public Customer create(Customer item) {
        Long currentStoreId = requireStoreId();
        item.setStoreId(currentStoreId);
        
        LocalDateTime now = LocalDateTime.now();
        if (item.getCreatedAt() == null) {
            item.setCreatedAt(now);
        }
        item.setUpdatedAt(now);
        
        return super.create(item);
    }

    @Override
    public List<Customer> findAll() {
        Long currentStoreId = requireStoreId();
        return super.findAll().stream()
                .filter(customer -> currentStoreId.equals(customer.getStoreId()))
                .toList();
    }

    @Override
    public Optional<Customer> findById(Long id) {
        Long currentStoreId = requireStoreId();
        return super.findById(id)
                .filter(customer -> currentStoreId.equals(customer.getStoreId()));
    }

    @Override
    public Customer update(Long id, Customer item) {
        Long currentStoreId = requireStoreId();
        Optional<Customer> existing = super.findById(id);
        
        if (existing.isEmpty() || !currentStoreId.equals(existing.get().getStoreId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, 
                    "You do not have permission to update this customer");
        }
        
        item.setId(id);
        item.setStoreId(currentStoreId);
        item.setCreatedAt(existing.get().getCreatedAt());
        item.setUpdatedAt(LocalDateTime.now());
        
        return super.update(id, item);
    }

    @Override
    public void delete(Long id) {
        Long currentStoreId = requireStoreId();
        Optional<Customer> existing = super.findById(id);
        
        if (existing.isEmpty() || !currentStoreId.equals(existing.get().getStoreId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, 
                    "You do not have permission to delete this customer");
        }
        
        super.delete(id);
    }

    private Long requireStoreId() {
        Long storeId = TenantContext.getStoreId();
        if (storeId == null) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, 
                    "Tenant context not found");
        }
        return storeId;
    }
}

