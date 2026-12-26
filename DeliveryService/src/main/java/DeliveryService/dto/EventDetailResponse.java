package DeliveryService.dto;

import DeliveryService.entity.Event;
import java.time.Instant;
import java.util.Map;

public record EventDetailResponse(String id, String eventType, Map<String, Object> data,
                                  Instant createdAt) {

    public static EventDetailResponse from(Event e) {
        return new EventDetailResponse(e.getId(), e.getEventType(), e.getPayload(),
                e.getCreatedAt());
    }
}
