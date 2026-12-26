package EventService.dto;

import java.time.Instant;

import EventService.entity.Event;

public record EventSummaryResponse(String id, String eventType, Instant createdAt) {

    public static EventSummaryResponse from(Event e) {
        return new EventSummaryResponse(e.getId(), e.getEventType(), e.getCreatedAt());
    }
}
