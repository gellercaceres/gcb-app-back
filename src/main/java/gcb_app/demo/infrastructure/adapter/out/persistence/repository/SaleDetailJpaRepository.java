package gcb_app.demo.infrastructure.adapter.out.persistence.repository;

import gcb_app.demo.infrastructure.adapter.out.persistence.entity.SaleDetailEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SaleDetailJpaRepository extends JpaRepository<SaleDetailEntity, Long> {
}

