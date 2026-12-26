package DeliveryService.dto;

import DeliveryService.entity.Destination;

import java.time.Instant;

public record DestinationResponse(Long id, String url, String eventType,
                                  boolean active, Instant createdAt) {

    public static DestinationResponse from(Destination d) {
        return new DestinationResponse(d.getId(), d.getUrl(), d.getEventType(),
                d.isActive(), d.getCreatedAt());
    }
}
