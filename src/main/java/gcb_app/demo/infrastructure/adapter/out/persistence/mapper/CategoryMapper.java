package gcb_app.demo.infrastructure.adapter.out.persistence.mapper;

import gcb_app.demo.domain.model.Category;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.CategoryEntity;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper implements DomainMapper<Category, CategoryEntity> {

    @Override
    public Category toDomain(CategoryEntity entity) {
        if (entity == null) {
            return null;
        }
        Category model = new Category();
        model.setId(entity.getId());
        model.setStoreId(entity.getStoreId());
        model.setName(entity.getName());
        model.setStatus(entity.getStatus());
        model.setCreatedAt(entity.getCreatedAt());
        model.setUpdatedAt(entity.getUpdatedAt());
        return model;
    }

    @Override
    public CategoryEntity toEntity(Category domain) {
        if (domain == null) {
            return null;
        }
        CategoryEntity entity = new CategoryEntity();
        entity.setId(domain.getId());
        entity.setStoreId(domain.getStoreId());
        entity.setName(domain.getName());
        entity.setStatus(domain.getStatus());
        entity.setCreatedAt(domain.getCreatedAt());
        entity.setUpdatedAt(domain.getUpdatedAt());
        return entity;
    }
}

