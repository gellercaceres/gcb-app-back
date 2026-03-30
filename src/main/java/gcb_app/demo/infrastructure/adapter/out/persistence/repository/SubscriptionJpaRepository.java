package gcb_app.demo.infrastructure.adapter.out.persistence.repository;

import gcb_app.demo.infrastructure.adapter.out.persistence.entity.SubscriptionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubscriptionJpaRepository extends JpaRepository<SubscriptionEntity, Long> {
}

