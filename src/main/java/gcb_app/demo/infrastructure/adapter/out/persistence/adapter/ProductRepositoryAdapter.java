package gcb_app.demo.infrastructure.adapter.out.persistence.adapter;

import gcb_app.demo.domain.model.Product;
import gcb_app.demo.infrastructure.adapter.out.persistence.GenericRepositoryAdapter;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.ProductEntity;
import gcb_app.demo.infrastructure.adapter.out.persistence.mapper.ProductMapper;
import gcb_app.demo.infrastructure.adapter.out.persistence.repository.ProductJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class ProductRepositoryAdapter extends GenericRepositoryAdapter<Product, ProductEntity, Long> {

    public ProductRepositoryAdapter(ProductJpaRepository repository, ProductMapper mapper) {
        super(repository, mapper);
    }
}

