package gcb_app.demo.application.service;

import gcb_app.demo.domain.model.Category;
import gcb_app.demo.infrastructure.adapter.out.persistence.adapter.CategoryRepositoryAdapter;
import gcb_app.demo.infrastructure.security.TenantContext;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.FORBIDDEN;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class CategoryService extends GenericCrudService<Category, Long> {

    public CategoryService(CategoryRepositoryAdapter repositoryAdapter) {
        super(repositoryAdapter);
    }

    @Override
    public Category create(Category item) {
        Long currentStoreId = requireStoreId();
        item.setStoreId(currentStoreId);
        if (item.getStatus() == null || item.getStatus().isBlank()) {
            item.setStatus("ACTIVE");
        }
        LocalDateTime now = LocalDateTime.now();
        if (item.getCreatedAt() == null) {
            item.setCreatedAt(now);
        }
        item.setUpdatedAt(now);
        return super.create(item);
    }

    @Override
    public List<Category> findAll() {
        Long currentStoreId = requireStoreId();
        return super.findAll().stream()
                .filter(category -> currentStoreId.equals(category.getStoreId()))
                .toList();
    }

    @Override
    public Optional<Category> findById(Long id) {
        Long currentStoreId = requireStoreId();
        return super.findById(id)
                .filter(category -> currentStoreId.equals(category.getStoreId()));
    }

    @Override
    public Category update(Long id, Category item) {
        Long currentStoreId = requireStoreId();
        Category existing = super.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Resource not found: " + id));

        if (!currentStoreId.equals(existing.getStoreId())) {
            throw new ResponseStatusException(FORBIDDEN, "You can only update categories from your own store");
        }

        item.setStoreId(currentStoreId);
        item.setCreatedAt(existing.getCreatedAt());
        item.setUpdatedAt(LocalDateTime.now());
        return super.update(id, item);
    }

    @Override
    public void delete(Long id) {
        Long currentStoreId = requireStoreId();
        Category existing = super.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Resource not found: " + id));

        if (!currentStoreId.equals(existing.getStoreId())) {
            throw new ResponseStatusException(FORBIDDEN, "You can only delete categories from your own store");
        }

        super.delete(id);
    }

    private Long requireStoreId() {
        Long storeId = TenantContext.getStoreId();
        if (storeId == null) {
            throw new ResponseStatusException(FORBIDDEN, "Store context not available");
        }
        return storeId;
    }
}

