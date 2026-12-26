package EventService.dto;

import java.time.Instant;

import EventService.entity.Destination;

public record DestinationResponse(Long id, String url, String eventType,
                                  boolean active, Instant createdAt) {

    public static DestinationResponse from(Destination d) {
        return new DestinationResponse(d.getId(), d.getUrl(), d.getEventType(),
                d.isActive(), d.getCreatedAt());
    }
}
