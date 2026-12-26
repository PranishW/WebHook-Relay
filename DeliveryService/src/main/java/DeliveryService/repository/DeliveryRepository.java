package DeliveryService.repository;

import DeliveryService.entity.Delivery;
import enums.DeliveryStatus;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface DeliveryRepository extends JpaRepository<Delivery, Long> {

    List<Delivery> findByOwnerIdOrderByCreatedAtDesc(String ownerId, Pageable pageable);

    Optional<Delivery> findByIdAndOwnerId(Long id, String ownerId);

    long countByOwnerIdAndStatus(String ownerId, DeliveryStatus status);

    @Query("select count(distinct d.eventId) from Delivery d where d.ownerId = :ownerId")
    long countEvents(@Param("ownerId") String ownerId);
}
