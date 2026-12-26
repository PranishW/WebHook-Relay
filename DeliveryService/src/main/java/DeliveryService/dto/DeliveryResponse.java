package DeliveryService.dto;

import DeliveryService.entity.Delivery;
import DeliveryService.entity.DeliveryStatus;
import java.time.Instant;

public record DeliveryResponse(Long id, String eventId, String eventType, String url,
                               DeliveryStatus status, int attemptCount,
                               Instant nextAttemptAt, Instant createdAt) {

    public static DeliveryResponse from(Delivery d) {
        return new DeliveryResponse(d.getId(), d.getEventId(), d.getEventType(),
                d.getDestination().getUrl(), d.getStatus(), d.getAttemptCount(),
                d.getNextAttemptAt(), d.getCreatedAt());
    }
}
