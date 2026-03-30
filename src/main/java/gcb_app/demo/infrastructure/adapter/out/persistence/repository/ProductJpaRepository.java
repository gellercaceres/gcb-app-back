package gcb_app.demo.infrastructure.adapter.out.persistence.repository;

import gcb_app.demo.infrastructure.adapter.out.persistence.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductJpaRepository extends JpaRepository<ProductEntity, Long> {
}

