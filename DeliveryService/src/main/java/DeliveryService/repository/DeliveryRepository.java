package DeliveryService.repository;

import DeliveryService.entity.Delivery;
import DeliveryService.entity.DeliveryStatus;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DeliveryRepository extends JpaRepository<Delivery, Long> {

    @EntityGraph(attributePaths = "destination")
    List<Delivery> findByDestinationOwnerIdOrderByCreatedAtDesc(String ownerId, Pageable pageable);

    long countByDestinationOwnerIdAndStatus(String ownerId, DeliveryStatus status);

    @Query("select count(distinct d.eventId) from Delivery d where d.destination.ownerId = :ownerId")
    long countEvents(@Param("ownerId") String ownerId);
}
