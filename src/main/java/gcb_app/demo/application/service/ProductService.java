package gcb_app.demo.application.service;

import gcb_app.demo.domain.model.Product;
import gcb_app.demo.infrastructure.adapter.out.persistence.adapter.ProductRepositoryAdapter;
import gcb_app.demo.infrastructure.security.TenantContext;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.FORBIDDEN;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class ProductService extends GenericCrudService<Product, Long> {

    public ProductService(ProductRepositoryAdapter repositoryAdapter) {
        super(repositoryAdapter);
    }

    @Override
    public Product create(Product item) {
        Long currentStoreId = requireStoreId();

        // Always bind product to the authenticated tenant store.
        item.setStoreId(currentStoreId);

        if (item.getPurchasePrice() == null && item.getSalePrice() != null) {
            item.setPurchasePrice(item.getSalePrice());
        }
        if (item.getSalePrice() == null && item.getPurchasePrice() != null) {
            item.setSalePrice(item.getPurchasePrice());
        }
        if (item.getPurchasePrice() == null && item.getSalePrice() == null) {
            item.setPurchasePrice(BigDecimal.ZERO);
            item.setSalePrice(BigDecimal.ZERO);
        }
        if (item.getMinStock() == null) {
            item.setMinStock(0);
        }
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
    public List<Product> findAll() {
        Long currentStoreId = requireStoreId();
        return super.findAll().stream()
                .filter(product -> currentStoreId.equals(product.getStoreId()))
                .toList();
    }

    @Override
    public Optional<Product> findById(Long id) {
        Long currentStoreId = requireStoreId();
        return super.findById(id)
                .filter(product -> currentStoreId.equals(product.getStoreId()));
    }

    @Override
    public Product update(Long id, Product item) {
        Long currentStoreId = requireStoreId();
        Product existing = super.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Resource not found: " + id));

        if (!currentStoreId.equals(existing.getStoreId())) {
            throw new ResponseStatusException(FORBIDDEN, "You can only update products from your own store");
        }

        item.setStoreId(currentStoreId);
        item.setCreatedAt(existing.getCreatedAt());
        item.setUpdatedAt(LocalDateTime.now());
        return super.update(id, item);
    }

    @Override
    public void delete(Long id) {
        Long currentStoreId = requireStoreId();
        Product existing = super.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Resource not found: " + id));

        if (!currentStoreId.equals(existing.getStoreId())) {
            throw new ResponseStatusException(FORBIDDEN, "You can only delete products from your own store");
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

