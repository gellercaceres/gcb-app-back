package gcb_app.demo.infrastructure.adapter.out.persistence.adapter;

import gcb_app.demo.domain.model.Category;
import gcb_app.demo.infrastructure.adapter.out.persistence.GenericRepositoryAdapter;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.CategoryEntity;
import gcb_app.demo.infrastructure.adapter.out.persistence.mapper.CategoryMapper;
import gcb_app.demo.infrastructure.adapter.out.persistence.repository.CategoryJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class CategoryRepositoryAdapter extends GenericRepositoryAdapter<Category, CategoryEntity, Long> {

    public CategoryRepositoryAdapter(CategoryJpaRepository repository, CategoryMapper mapper) {
        super(repository, mapper);
    }
}

