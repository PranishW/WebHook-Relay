package DeliveryService.repository;

import DeliveryService.entity.Destination;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DestinationRepository extends JpaRepository<Destination, Long> {
    boolean existsByOwnerIdAndUrlAndEventType(String ownerId, String url, String eventType);
    List<Destination> findByOwnerIdAndEventTypeAndActiveTrue(String ownerId, String eventType);
    List<Destination> findByOwnerIdOrderByIdDesc(String ownerId);
    Optional<Destination> findByIdAndOwnerId(Long id, String ownerId);
    boolean existsByOwnerIdAndUrlAndEventTypeAndIdNot(
            String ownerId, String url, String eventType, Long id);
}
