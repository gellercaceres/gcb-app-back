package gcb_app.demo.infrastructure.adapter.out.persistence.repository;

import gcb_app.demo.infrastructure.adapter.out.persistence.entity.PurchaseDetailEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PurchaseDetailJpaRepository extends JpaRepository<PurchaseDetailEntity, Long> {
}

