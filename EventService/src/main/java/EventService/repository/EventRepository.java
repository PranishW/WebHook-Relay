package EventService.repository;

import EventService.entity.Event;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.Optional;

public interface EventRepository extends JpaRepository<Event, String> {

    Optional<Event> findByIdAndOwnerId(
            String id,
            String ownerId
    );

    Optional<Event> findByOwnerIdAndIdempotencyKey(
            String ownerId,
            String idempotencyKey
    );

    @Query("""
            SELECT e FROM Event e
            WHERE e.ownerId = :ownerId
              AND (:eventType IS NULL OR e.eventType = :eventType)
              AND (:from IS NULL OR e.createdAt >= :from)
              AND (:to IS NULL OR e.createdAt <= :to)
            ORDER BY e.createdAt DESC, e.id DESC
            """)
    Page<Event> search(
            @Param("ownerId") String ownerId,
            @Param("eventType") String eventType,
            @Param("from") Instant from,
            @Param("to") Instant to,
            Pageable pageable
    );
}