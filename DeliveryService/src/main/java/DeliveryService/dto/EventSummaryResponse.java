package DeliveryService.dto;

import DeliveryService.entity.Event;
import java.time.Instant;

public record EventSummaryResponse(String id, String eventType, Instant createdAt) {

    public static EventSummaryResponse from(Event e) {
        return new EventSummaryResponse(e.getId(), e.getEventType(), e.getCreatedAt());
    }
}
