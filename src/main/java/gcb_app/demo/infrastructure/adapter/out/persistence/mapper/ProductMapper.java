package gcb_app.demo.infrastructure.adapter.out.persistence.mapper;

import gcb_app.demo.domain.model.Product;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.ProductEntity;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper implements DomainMapper<Product, ProductEntity> {

    @Override
    public Product toDomain(ProductEntity entity) {
        if (entity == null) {
            return null;
        }
        Product model = new Product();
        model.setId(entity.getId());
        model.setStoreId(entity.getStoreId());
        model.setCategoryId(entity.getCategoryId());
        model.setName(entity.getName());
        model.setDescription(entity.getDescription());
        model.setBarcode(entity.getBarcode());
        model.setPurchasePrice(entity.getPurchasePrice());
        model.setSalePrice(entity.getSalePrice());
        model.setStock(entity.getStock());
        model.setMinStock(entity.getMinStock());
        model.setStatus(entity.getStatus());
        model.setCreatedAt(entity.getCreatedAt());
        model.setUpdatedAt(entity.getUpdatedAt());
        return model;
    }

    @Override
    public ProductEntity toEntity(Product domain) {
        if (domain == null) {
            return null;
        }
        ProductEntity entity = new ProductEntity();
        entity.setId(domain.getId());
        entity.setStoreId(domain.getStoreId());
        entity.setCategoryId(domain.getCategoryId());
        entity.setName(domain.getName());
        entity.setDescription(domain.getDescription());
        entity.setBarcode(domain.getBarcode());
        entity.setPurchasePrice(domain.getPurchasePrice());
        entity.setSalePrice(domain.getSalePrice());
        entity.setStock(domain.getStock());
        entity.setMinStock(domain.getMinStock());
        entity.setStatus(domain.getStatus());
        entity.setCreatedAt(domain.getCreatedAt());
        entity.setUpdatedAt(domain.getUpdatedAt());
        return entity;
    }
}

