package DeliveryService.repository;

import DeliveryService.entity.DeliveryStatus;
import DeliveryService.entity.Event;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.Optional;

public interface EventRepository extends JpaRepository<Event, String> {

    Optional<Event> findByIdAndOwnerId(String id, String ownerId);

    Optional<Event> findByOwnerIdAndIdempotencyKey(String ownerId, String idempotencyKey);

    @Query("""
            select e from Event e
            where e.ownerId = :ownerId
              and (:eventType is null or e.eventType = :eventType)
              and (:from is null or e.createdAt >= :from)
              and (:to is null or e.createdAt <= :to)
              and (:status is null or exists (
                    select d.id from Delivery d
                    where d.eventId = e.id and d.status = :status))
            order by e.createdAt desc
            """)
    Page<Event> search(@Param("ownerId") String ownerId,
                       @Param("eventType") String eventType,
                       @Param("status") DeliveryStatus status,
                       @Param("from") Instant from,
                       @Param("to") Instant to,
                       Pageable pageable);
}
