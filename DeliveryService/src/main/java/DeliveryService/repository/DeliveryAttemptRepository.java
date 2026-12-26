package DeliveryService.repository;

import DeliveryService.entity.DeliveryAttempt;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DeliveryAttemptRepository extends JpaRepository<DeliveryAttempt, Long> {
    List<DeliveryAttempt> findByDeliveryIdOrderByAttemptedAtAsc(Long deliveryId);
}
