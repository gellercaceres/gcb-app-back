package gcb_app.demo.application.service;

import gcb_app.demo.domain.model.Store;
import gcb_app.demo.infrastructure.adapter.out.persistence.adapter.StoreRepositoryAdapter;
import gcb_app.demo.infrastructure.security.TenantContext;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.NOT_FOUND;
import static org.springframework.http.HttpStatus.FORBIDDEN;

@Service
public class StoreService extends GenericCrudService<Store, Long> {

    public StoreService(StoreRepositoryAdapter repositoryAdapter) {
        super(repositoryAdapter);
    }

    @Override
    public List<Store> findAll() {
        return findById(requireStoreId()).stream().toList();
    }

    public Store findCurrentStore() {
        Long currentStoreId = requireStoreId();
        return super.findById(currentStoreId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Store not found: " + currentStoreId));
    }

    @Override
    public Optional<Store> findById(Long id) {
        if (!id.equals(requireStoreId())) {
            return Optional.empty();
        }
        return super.findById(id);
    }

    @Override
    public Store update(Long id, Store item) {
        Long currentStoreId = requireStoreId();
        if (!id.equals(currentStoreId)) {
            throw new ResponseStatusException(FORBIDDEN, "You can only update your own store");
        }
        return super.update(currentStoreId, item);
    }

    @Override
    public void delete(Long id) {
        Long currentStoreId = requireStoreId();
        if (!id.equals(currentStoreId)) {
            throw new ResponseStatusException(FORBIDDEN, "You can only delete your own store");
        }
        super.delete(currentStoreId);
    }

    private Long requireStoreId() {
        Long storeId = TenantContext.getStoreId();
        if (storeId == null) {
            throw new ResponseStatusException(FORBIDDEN, "Store context not available");
        }
        return storeId;
    }
}

